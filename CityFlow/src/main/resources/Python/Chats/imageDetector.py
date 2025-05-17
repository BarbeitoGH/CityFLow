#!/usr/bin/env python
"""
Dispara una alerta cuando se detecta el gesto “cinco dedos” DOS veces
en una ventana de 10 s.  Envía la señal a un endpoint HTTP de Java
y también escribe “ALERT” por stdout (por si prefieres leer el stream).
"""
import cv2, mediapipe as mp, time, sys, json, requests, argparse, os, signal

# --- Configurables ----------------------------------------------------------------
ALERT_URL = "http://localhost:9090/gesto"      # endpoint que expondrá Java
COOLDOWN   = 10                                # seg. entre la 1.ª y 2.ª vez
CAMERA_ID  = 0                                 # webcam por defecto
# ----------------------------------------------------------------------------------

mp_hands = mp.solutions.hands
hands    = mp_hands.Hands(max_num_hands=1)
mp_draw  = mp.solutions.drawing_utils

def fingers_up(hand):
    tip_ids = [8, 12, 16, 20]            # índices de las puntas, pulgar aparte
    fingers = []
    # pulgar (miramos eje X)
    fingers.append(1 if hand.landmark[4].x < hand.landmark[2].x else 0)
    # resto (eje Y)
    for i, tip in enumerate(tip_ids):
        fingers.append(1 if hand.landmark[tip].y < hand.landmark[tip-2].y else 0)
    return fingers

def send_alert():
    # 1) Notificación REST a la app Java -----------------------
    try:
        requests.post(ALERT_URL, json={"alert": "double_five"})
    except Exception as e:
        print(f"[WARN] no pude notificar a Java: {e}", file=sys.stderr)

    # 2) Mensaje por stdout (útil si sólo lees la salida) ------
    print("ALERT", flush=True)

def main(cam_id):
    cap = cv2.VideoCapture(cam_id)
    last_five_times = []                 # marcas de tiempo de cada “5 dedos”
    five_prev = False                    # para detectar flanco de subida

    while cap.isOpened():
        ok, img = cap.read()
        if not ok: break
        img_rgb = cv2.cvtColor(img, cv2.COLOR_BGR2RGB)
        result  = hands.process(img_rgb)

        if result.multi_hand_landmarks:
            hand = result.multi_hand_landmarks[0]
            cnt  = sum(fingers_up(hand))
            mp_draw.draw_landmarks(img, hand, mp_hands.HAND_CONNECTIONS)

            # flanco de subida: pasamos de !=5 a 5
            if cnt == 5 and not five_prev:
                t = time.time()
                last_five_times = [x for x in last_five_times if t - x <= COOLDOWN]
                last_five_times.append(t)
                if len(last_five_times) >= 2:          # ¡gesto confirmado!
                    send_alert()
                    last_five_times.clear()             # reiniciamos ventana
            five_prev = (cnt == 5)

            cv2.putText(img, str(cnt), (10,70),
                        cv2.FONT_HERSHEY_PLAIN, 3, (255,255,255), 3)

        cv2.imshow("Gestos", img)
        if cv2.waitKey(1) & 0xFF == 27:                 # «Esc» para salir
            break

    cap.release()
    cv2.destroyAllWindows()

if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("-c", "--camera", type=int, default=CAMERA_ID)
    args = parser.parse_args()
    main(args.camera)
