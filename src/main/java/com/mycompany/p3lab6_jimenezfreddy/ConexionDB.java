/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p3lab6_jimenezfreddy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author HP
 */
public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/taller_jdbc_fjimenez";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection conectar() {
        Connection conexion = null;
        try {
            // Cargar el Driver (Opcional en versiones nuevas de JDBC, pero recomendado)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer conexión
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion exitosa a la Base de Datos");

        } catch (ClassNotFoundException e) {
            System.out.println("Error: Driver no encontrado. " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error de SQL: " + e.getMessage());
        }
        return conexion;
    }
}
