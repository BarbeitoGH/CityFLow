package com.example.cityflow.Modelo;

import java.sql.*;

public class ConexionBBDD {
    private static final String URL = "jdbc:mariadb://195.235.211.197/test";
    private static final String USER = "root";
    private static final String PASS = "";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Agregar usuario
    public boolean agregarUsuario(String usuario, String nombre, String contraseña, String correo, String rol) {
        String sql = "INSERT INTO Usuarios (usuario, nombre, contraseña, correo, rol) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = conectar();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, usuario);
            pstmt.setString(2, nombre);
            pstmt.setString(3, contraseña);
            pstmt.setString(4, correo);
            pstmt.setString(5, rol);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al agregar usuario: " + e.getMessage());
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Modificar usuario
    public boolean modificarUsuario(String usuario, String nuevoNombre, String nuevaContraseña, String nuevoCorreo, String nuevoRol) {
        String sql = "UPDATE Usuarios SET nombre = ?, contraseña = ?, correo = ?, rol = ? WHERE usuario = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = conectar();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nuevoNombre);
            pstmt.setString(2, nuevaContraseña);
            pstmt.setString(3, nuevoCorreo);
            pstmt.setString(4, nuevoRol);
            pstmt.setString(5, usuario);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al modificar usuario: " + e.getMessage());
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Eliminar usuario
    public boolean eliminarUsuario(String usuario) {
        String sql = "DELETE FROM Usuarios WHERE usuario = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = conectar();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, usuario);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Consultar usuarios
    public void consultarUsuarios() {
        String sql = "SELECT * FROM Usuarios";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = conectar();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                        + ", Usuario: " + rs.getString("usuario")
                        + ", Nombre: " + rs.getString("nombre")
                        + ", Correo: " + rs.getString("correo")
                        + ", Rol: " + rs.getString("rol"));
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar usuarios: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
