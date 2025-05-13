package com.example.cityflow.Modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ConexionBBDD {
    private static final String URL = "jdbc:mariadb://195.235.211.197/pii2_Cityflow";
    private static final String USER = "pii2_Cityflow";
    private static final String PASS = "secure_password";

    private int id;

    public void setId(int id) {
        this.id = id;
    }

    public void logout() {
        this.id = 0;
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // ✅ Agregar usuario correctamente con RETURN_GENERATED_KEYS
    public boolean agregarUsuario(String usuario, String nombre, String correo, String rol, String contraseña) {
        String sqlUsuario = "INSERT INTO usuarioglobal (usuario, rol, nombre, correo) VALUES (?, ?, ?, ?)";
        String sqlLogin = "INSERT INTO login (id_usuario, contraseña) VALUES (?, ?)";

        Connection conn = null;
        PreparedStatement pstmtUsuario = null;
        PreparedStatement pstmtLogin = null;
        ResultSet rs = null;

        try {
            conn = conectar();
            conn.setAutoCommit(false); // 🔒 Transacción

            pstmtUsuario = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS);
            pstmtUsuario.setString(1, usuario);
            pstmtUsuario.setString(2, rol);
            pstmtUsuario.setString(3, nombre);
            pstmtUsuario.setString(4, correo);
            pstmtUsuario.executeUpdate();

            rs = pstmtUsuario.getGeneratedKeys();
            int idUsuario = -1;
            if (rs.next()) {
                idUsuario = rs.getInt(1);
            } else {
                throw new SQLException("No se pudo obtener el ID generado.");
            }

            pstmtLogin = conn.prepareStatement(sqlLogin);
            pstmtLogin.setInt(1, idUsuario);
            pstmtLogin.setString(2, contraseña);
            pstmtLogin.executeUpdate();

            conn.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Error al agregar usuario: " + e.getMessage());
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            return false;

        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmtUsuario != null) pstmtUsuario.close();
                if (pstmtLogin != null) pstmtLogin.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public int obtenerIdUsuario(String nombreUsuario) {
        String sql = "SELECT id FROM usuarioglobal WHERE usuario = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombreUsuario);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener ID del usuario: " + e.getMessage());
        }
        return -1; // Retorna -1 si no encuentra el usuario
    }

    // ✅ Verificar contraseña
    public boolean verificarContraseña(String usuario, String contraseña) {
        String sqlGetUserId = "SELECT id FROM usuarioglobal WHERE usuario = ?";
        String sqlCheckLogin = "SELECT * FROM login WHERE id_usuario = ? AND contraseña = ?";

        Connection conn = null;
        PreparedStatement pstmtUserId = null;
        PreparedStatement pstmtLogin = null;
        ResultSet rsUserId = null;
        ResultSet rsLogin = null;

        try {
            conn = conectar();

            pstmtUserId = conn.prepareStatement(sqlGetUserId);
            pstmtUserId.setString(1, usuario);
            rsUserId = pstmtUserId.executeQuery();

            if (rsUserId.next()) {
                int userId = rsUserId.getInt("id");

                pstmtLogin = conn.prepareStatement(sqlCheckLogin);
                pstmtLogin.setInt(1, userId);
                pstmtLogin.setString(2, contraseña);
                rsLogin = pstmtLogin.executeQuery();

                if (rsLogin.next()) {
                    setId(userId);
                    return true;
                }
            }
            return false;

        } catch (SQLException e) {
            System.err.println("❌ Error durante la verificación: " + e.getMessage());
            return false;

        } finally {
            try {
                if (rsLogin != null) rsLogin.close();
                if (rsUserId != null) rsUserId.close();
                if (pstmtLogin != null) pstmtLogin.close();
                if (pstmtUserId != null) pstmtUserId.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public UsuarioGlobal obtenerUsuario(String username) {
        String sql = """
                SELECT u.nombre, u.usuario, l.contraseña, u.correo, u.rol
                FROM usuarioglobal u
                JOIN login l ON u.id = l.id_usuario
                WHERE u.usuario = ?""";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = conectar();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return new UsuarioGlobal(
                        rs.getString("nombre"),
                        rs.getString("usuario"),
                        rs.getString("contraseña"),
                        rs.getString("correo"),
                        rs.getString("rol")
                );
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener usuario: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    // ✅ Métodos relacionados con los mensajes ajustados para la tabla `chatea`

    public void enviarMensaje(int remitenteId, int destinatarioId, String mensaje) {
        // Verificar que el destinatario existe
        String verificarUsuarioSQL = "SELECT COUNT(*) AS total FROM usuarioglobal WHERE id = ?";
        try (Connection conn = conectar();
             PreparedStatement verificarStmt = conn.prepareStatement(verificarUsuarioSQL)) {
            verificarStmt.setInt(1, destinatarioId);
            ResultSet rs = verificarStmt.executeQuery();
            if (rs.next() && rs.getInt("total") == 0) {
                throw new SQLException("El destinatario no existe en la base de datos.");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al verificar usuario: " + e.getMessage());
            return;
        }

        // Insertar el mensaje
        String sql = "INSERT INTO chatea (id_usuario1, id_usaurio2, texto, time) VALUES (?, ?, ?, NOW())";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, remitenteId);
            pstmt.setInt(2, destinatarioId);
            pstmt.setString(3, mensaje);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al enviar mensaje: " + e.getMessage());
        }
    }

    public boolean enviarMensajeAUsuario(int gestorId, int usuarioId, String texto) {
        String sql = "INSERT INTO chatea (id_usuario1, id_usaurio2, texto, time) VALUES (?, ?, ?, NOW())";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, gestorId); // Remitente: el gestor
            pstmt.setInt(2, usuarioId); // Destinatario: el usuario
            pstmt.setString(3, texto);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Error al enviar mensaje al usuario: " + e.getMessage());
            return false;
        }
    }

    public int obtenerGestorAleatorio() {
        String sql = "SELECT id FROM usuarioglobal WHERE rol = 'gestor' ORDER BY RAND() LIMIT 1";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener gestor aleatorio: " + e.getMessage());
        }
        return -1; // Retorna -1 si no se encuentra ningún gestor
    }

    public int asignarGestorSiNoExiste(int idUsuario) {
        String consultaExistente = "SELECT id_gestor FROM asignacion_gestor WHERE id_usuario = ?";
        String insertarAsignacion = "INSERT INTO asignacion_gestor (id_usuario, id_gestor) VALUES (?, ?)";

        try (Connection conn = conectar();
             PreparedStatement pstmtConsulta = conn.prepareStatement(consultaExistente)) {
            pstmtConsulta.setInt(1, idUsuario);
            ResultSet rs = pstmtConsulta.executeQuery();

            if (rs.next()) {
                // Si ya existe una asignación, devolver el ID del gestor asignado
                return rs.getInt("id_gestor");
            } else {
                // Si no hay asignación, selecciona un gestor aleatorio
                int gestorId = obtenerGestorAleatorio();
                if (gestorId != -1) {
                    try (PreparedStatement pstmtInsertar = conn.prepareStatement(insertarAsignacion)) {
                        pstmtInsertar.setInt(1, idUsuario);
                        pstmtInsertar.setInt(2, gestorId);
                        pstmtInsertar.executeUpdate();
                    }
                }
                return gestorId;
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al asignar gestor: " + e.getMessage());
        }
        return -1; // Retorna -1 si ocurre un error
    }

    public boolean enviarMensajeAGestorAsignado(int idUsuario, String texto) {
        // Obtener el gestor asignado al usuario
        int gestorId = asignarGestorSiNoExiste(idUsuario);
        if (gestorId == -1) {
            System.err.println("❌ No se pudo asignar un gestor.");
            return false;
        }

        // Insertar el mensaje en la tabla `chatea`
        String sql = "INSERT INTO chatea (id_usuario1, id_usaurio2, texto, time) VALUES (?, ?, ?, NOW())";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idUsuario); // Remitente: el usuario
            pstmt.setInt(2, gestorId); // Destinatario: el gestor
            pstmt.setString(3, texto);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Error al enviar mensaje al gestor asignado: " + e.getMessage());
            return false;
        }
    }

    public ObservableList<String> obtenerMensajes(int idUsuario) {
        ObservableList<String> mensajes = FXCollections.observableArrayList();
        String sql = """
        SELECT id_usuario1 AS remitente, id_usaurio2 AS destinatario, texto, time
        FROM chatea
        WHERE id_usuario1 = ? OR id_usaurio2 = ?
        ORDER BY time ASC
    """;

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idUsuario); // Mensajes enviados por el usuario
            pstmt.setInt(2, idUsuario); // Mensajes recibidos por el usuario
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int remitenteId = rs.getInt("remitente");
                String texto = rs.getString("texto");
                Timestamp time = rs.getTimestamp("time");

                String mensaje = "[%s] %s: %s".formatted(
                        time,
                        (remitenteId == idUsuario ? "Yo" : "ID"),
                        texto
                );
                mensajes.add(mensaje);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener mensajes: " + e.getMessage());
        }

        return mensajes;
    }

    // ✅ Método para obtener los usuarios asignados a un gestor
    public List<Integer> obtenerUsuariosAsignados(int gestorId) {
        List<Integer> usuarios = new ArrayList<>();
        String sql = "SELECT id_usuario FROM asignacion_gestor WHERE id_gestor = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, gestorId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int idUsuario = rs.getInt("id_usuario");
                usuarios.add(idUsuario);
                System.out.println("Usuario asignado al gestor: " + idUsuario); // Depuración
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener usuarios asignados: " + e.getMessage());
        }
        return usuarios;
    }

    // ✅ Método para obtener el nombre de un usuario por su ID
    public String obtenerNombreUsuario(int usuarioId) {
        String sql = "SELECT usuario FROM usuarioglobal WHERE id = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("usuario");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener nombre de usuario: " + e.getMessage());
        }
        return null;
    }

    // ✅ Método para realizar una sugerencia
    public boolean realizarSugerencia(int usuarioId, String linea, String asunto, String descripcion) {
        String sql = "INSERT INTO sugin (id_usuario, linea, asunto, descripcion) VALUES (?, ?, ?, ?)";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, usuarioId);
            pstmt.setString(2, linea);
            pstmt.setString(3, asunto);
            pstmt.setString(4, descripcion);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al realizar sugerencia: " + e.getMessage());
            return false;
        }
    }

    // ✅ Método para verificar si un usuario existe
    public boolean usuarioExiste(String usuario) {
        String sql = "SELECT COUNT(*) AS total FROM usuarioglobal WHERE usuario = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, usuario);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("total") > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar si el usuario existe: " + e.getMessage());
        }
        return false;
    }

    // ✅ Método para verificar si un correo existe
    public boolean correoExiste(String correo) {
        String sql = "SELECT COUNT(*) AS total FROM usuarioglobal WHERE correo = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, correo);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("total") > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar si el correo existe: " + e.getMessage());
        }
        return false;
    }

    public boolean pedirBus(String motivo, String lugar) {
        String sql = "INSERT INTO peticion (id_usuario, motivo, lugar) VALUES (?, ?, ?)";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id); // ID del usuario actual
            pstmt.setString(2, motivo);
            pstmt.setString(3, lugar);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Error al pedir bus: " + e.getMessage());
            return false;
        }
    }

    // ✅ Método para listar incidencias
    public ObservableList<Incidencia> listarIncidencias() {
        ObservableList<Incidencia> lista = FXCollections.observableArrayList();

        String sql = "SELECT * FROM sugin WHERE linea IS NOT NULL AND linea <> 'null'";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int idSugerencia = rs.getInt("id_sugerencia");
                int idUsuario = rs.getInt("id_usuario");
                String linea = rs.getString("linea");
                String asunto = rs.getString("asunto");
                String descripcion = rs.getString("descripcion");

                Incidencia inc = new Incidencia(idSugerencia, idUsuario, linea, asunto, descripcion);
                lista.add(inc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // ✅ Método para listar sugerencias
    public ObservableList<Sugerencia> listarSugerencias() {
        ObservableList<Sugerencia> lista = FXCollections.observableArrayList();

        String sql = "SELECT * FROM sugin WHERE linea = 'null'";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int idSugerencia = rs.getInt("id_sugerencia");
                int idUsuario = rs.getInt("id_usuario");
                String asunto = rs.getString("asunto");
                String descripcion = rs.getString("descripcion");

                Sugerencia sug = new Sugerencia(idSugerencia, idUsuario, asunto, descripcion);
                lista.add(sug);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // ✅ Método para listar peticiones
    public ObservableList<Peticion> listarPeticiones() {
        ObservableList<Peticion> lista = FXCollections.observableArrayList();

        String sql = "SELECT * FROM peticion";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int idP = rs.getInt("id_peticion");
                int idU = rs.getInt("id_usuario");
                String motivo = rs.getString("motivo");
                String lugar = rs.getString("lugar");

                Peticion pet = new Peticion(idP, idU, motivo, lugar);
                lista.add(pet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    // ✅ Método para eliminar una incidencia
    public boolean eliminarIncidencia(int idSugerencia) {
        String sql = "DELETE FROM sugin WHERE id_sugerencia = ? AND linea IS NOT NULL AND linea <> 'null'";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idSugerencia);
            int affected = pstmt.executeUpdate();
            return affected > 0; // Retorna true si se eliminó al menos una fila
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar incidencia: " + e.getMessage());
            return false;
        }
    }

    // ✅ Método para eliminar una sugerencia
    public boolean eliminarSugerencia(int idSugerencia) {
        String sql = "DELETE FROM sugin WHERE id_sugerencia = ? AND linea = 'null'";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idSugerencia);
            int affected = pstmt.executeUpdate();
            return affected > 0; // Retorna true si se eliminó al menos una fila
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar sugerencia: " + e.getMessage());
            return false;
        }
    }

    // ✅ Método para eliminar una petición
    public boolean eliminarPeticion(int idPeticion) {
        String sql = "DELETE FROM peticion WHERE id_peticion = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idPeticion);
            int affected = pstmt.executeUpdate();
            return affected > 0; // Retorna true si se eliminó al menos una fila
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar petición: " + e.getMessage());
            return false;
        }
    }



}