package com.proyecto.conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

private static final String URL =
"jdbc:mysql://localhost:3307/bd_proyecto?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection obtenerConexion() {
        try {
            // Registrar el driver
        

            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos");
            return conexion;

        } catch (Exception e) {
            System.out.println("Error en la conexión");
            e.printStackTrace();
            return null;
        }
    }
}