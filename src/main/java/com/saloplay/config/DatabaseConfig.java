package com.saloplay.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    // URL compatible con MySQL 8 y Tomcat 9 en entorno local.
    private static final String URL = "jdbc:mysql://localhost:3306/saloplay_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    // No usar root sin password: credenciales por defecto del usuario de la app.
    private static final String USER = System.getenv().getOrDefault("DB_USER", "saloplay_user");

    private static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "Saloplay1234!");

    public static Connection getConnection() throws SQLException {
        // Carga explícita del driver para evitar problemas de descubrimiento en algunos despliegues.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se pudo cargar el driver JDBC de MySQL.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
