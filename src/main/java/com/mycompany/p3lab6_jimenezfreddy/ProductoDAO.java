/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p3lab6_jimenezfreddy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author HP
 */
public class ProductoDAO {
    public void insertarProducto(String nombre, double precio, int stock) {
        String sql = "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?)";

        try (Connection cn = ConexionDB.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, stock);

            ps.executeUpdate();
            System.out.println("Product registered successfully.");

        } catch (SQLException e) {
            System.out.println("Error inserting: " + e.getMessage());
        }
    }
    
    public void listarProductos() {
        String sql = "SELECT * FROM productos";

        try (Connection cn = ConexionDB.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("--- PRODUCT LIST ---");
            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("nombre") +
                    " | Price: $" + rs.getDouble("precio") +
                    " | Stock: " + rs.getInt("stock")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error listing: " + e.getMessage());
        }
    }

    public void actualizarProducto(int id, double nuevoPrecio) {
        String sql = "UPDATE productos SET precio = ? WHERE id = ?";

        try (Connection cn = ConexionDB.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setDouble(1, nuevoPrecio);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Product updated successfully.");
            } else {
                System.out.println("Record not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating: " + e.getMessage());
        }
    }

    public void eliminarProducto(int id) {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection cn = ConexionDB.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully.");
            } else {
                System.out.println("Record not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting: " + e.getMessage());
        }
    }

}
