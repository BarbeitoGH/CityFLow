#!/usr/bin/env python
"""
• Se ejecuta una sola vez desde VS Code / Visual Studio
• Escucha:  POST /start  → abre webcam y detecta gestos
            POST /stop   → cierra webcam
• Cuando detecta dos “cinco dedos” en <10 s envía
  POST http://localhost:9090/gesto  (Java lo recibe)
"""
from flask import Flask, jsonify
import threading, cv2, mediapipe as mp, time, requests

# ---------- configuración -----------------
CONTROL_PORT = 6000
ALERT_URL    = "http://localhost:9090/gesto"
COOLDOWN     = 10
CAMERA_ID    = 0
# ------------------------------------------

app = Flask(__name__)
mp_hands = mp.solutions.hands
hands    = mp_hands.Hands(max_num_hands=1)
mp_draw  = mp.solutions.drawing_utils

# ---- estado global del detector ----------
detector_on   = threading.Event()
thread_handle = None
# ------------------------------------------

def fingers_up(hand):
    tips = [8, 12, 16, 20]
    f = [1 if hand.landmark[4].x < hand.landmark[2].x else 0]
    f += [1 if hand.landmark[t].y < hand.landmark[t-2].y else 0 for t in tips]
    return f

def send_alert():
    try:
        requests.post(ALERT_URL, json={"alert": "double_five"}, timeout=2)
    except Exception as e:
        print("[WARN] no pude notificar a Java:", e)
    print("ALERT", flush=True)

def detector_loop():
    cap = cv2.VideoCapture(CAMERA_ID)
    last = []; five_prev = False
    while detector_on.is_set():
        ok, img = cap.read()
        if not ok: break
        img_rgb = cv2.cvtColor(img, cv2.COLOR_BGR2RGB)
        res = hands.process(img_rgb)
        if res.multi_hand_landmarks:
            h  = res.multi_hand_landmarks[0]
            cnt = sum(fingers_up(h))
            mp_draw.draw_landmarks(img, h, mp_hands.HAND_CONNECTIONS)
            if cnt == 5 and not five_prev:
                t = time.time()
                last = [x for x in last if t-x <= COOLDOWN] + [t]
                if len(last) >= 2:
                    send_alert(); last.clear()
            five_prev = (cnt == 5)
            cv2.putText(img, str(cnt), (10,70),
                        cv2.FONT_HERSHEY_PLAIN, 3, (255,255,255), 3)
        cv2.imshow("Gestos", img)
        if cv2.waitKey(1) & 0xFF == 27: detector_on.clear()
    cap.release(); cv2.destroyAllWindows()

@app.post("/start")
def start():
    global thread_handle
    if detector_on.is_set():
        return jsonify(status="already_running")
    detector_on.set()
    thread_handle = threading.Thread(target=detector_loop, daemon=True)
    thread_handle.start()
    return jsonify(status="started")

@app.post("/stop")
def stop():
    detector_on.clear()
    return jsonify(status="stopped")

@app.get("/status")
def status():
    return jsonify(running=detector_on.is_set())

if __name__ == "__main__":
    print(f"🖐  Gesture daemon ON  (http://localhost:{CONTROL_PORT})")
    app.run(host="0.0.0.0", port=CONTROL_PORT, debug=False)
