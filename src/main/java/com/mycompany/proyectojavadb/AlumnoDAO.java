/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectojavadb;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Garme
 */
public class AlumnoDAO {

    public void crear(String nombre, String correo) {
        String sql = "INSERT INTO Alumnos (nombre, correo) VALUES (?, ?)";
        Connection cn = ConexionDB.getConexion();
        if (cn == null) {
            System.err.println("No hay conexión.");
            return;
        }
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.executeUpdate();
            System.out.println("Alumno registrado correctamente.");
        } catch (SQLException e) {
            System.err.println("Error al registrar: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion();
        }
    }

    public void listar() {
        String sql = "SELECT ID, nombre, correo FROM Alumnos ORDER BY ID";
        Connection cn = ConexionDB.getConexion();
        if (cn == null) {
            System.err.println("No hay conexión.");
            return;
        }
        try (PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            System.out.printf("%-5s %-25s %s%n", "ID", "Nombre", "Correo");
            while (rs.next()) {
                {
                    System.out.printf("%-5d %-25s %s%n", rs.getInt("ID"),
                            rs.getString("nombre"), rs.getString("correo"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion();
        }
    }

    public void actualizar(int id, String nombre, String correo) {
        String sql = "UPDATE Alumnos SET nombre = ?, correo = ? WHERE ID = ?";
        Connection cn = ConexionDB.getConexion();
        if (cn == null) {
            System.err.println("No hay conexión.");
            return;
        }
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setInt(3, id);
            int filas = ps.executeUpdate();
            System.out.println(filas > 0 ? "Alumno actualizado." : "ID no encontrado.");
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM Alumnos WHERE ID = ?";
        Connection cn = ConexionDB.getConexion();
        if (cn == null) {
            System.err.println("No hay conexión.");
            return;
        }
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            System.out.println(filas > 0 ? "Alumno eliminado." : "ID no encontrado.");
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        } finally {
            ConexionDB.cerrarConexion();
        }
    }
}
