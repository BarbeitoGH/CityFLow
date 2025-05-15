package com.example.cityflow.Modelo;

import java.sql.*;

public class PasswordMigration {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:mariadb://195.235.211.197/pii2_Cityflow", "pii2_Cityflow", "secure_password");
             PreparedStatement selectStmt = conn.prepareStatement("SELECT id, contraseña FROM login");
             PreparedStatement updateStmt = conn.prepareStatement("UPDATE login SET contraseña = ?, salt = ? WHERE id = ?")) {

            ResultSet rs = selectStmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String plainPassword = rs.getString("contraseña");

                // Generar un nuevo salt y cifrar la contraseña
                String salt = PasswordUtils.generateSalt();
                String hashedPassword = PasswordUtils.hashPassword(plainPassword, salt);

                // Actualizar la base de datos
                updateStmt.setString(1, hashedPassword);
                updateStmt.setString(2, salt);
                updateStmt.setInt(3, id);
                updateStmt.executeUpdate();
            }

            System.out.println("Migración completada.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
