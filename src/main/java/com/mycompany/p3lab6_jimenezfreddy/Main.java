/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p3lab6_jimenezfreddy;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class Main {
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();
        Scanner sc = new Scanner(System.in);

        // Test sequence
        dao.eliminarProducto(33);

        sc.close();
    }
}
