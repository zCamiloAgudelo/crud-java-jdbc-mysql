/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author Usuario
 */
public class UsuarioDAO {

    public void insertar(Usuario u) {
        try {
            Connection conn = Conexion.conectar();

            String sql = "INSERT INTO usuarios(nombre, correo, contrasena) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getContrasena());

            ps.executeUpdate();

            System.out.println("✅ Usuario registrado");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }
    
    public void listar() {
    try {
        Connection conn = Conexion.conectar();

        String sql = "SELECT * FROM usuarios";
        PreparedStatement ps = conn.prepareStatement(sql);

        var rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Nombre: " + rs.getString("nombre"));
            System.out.println("Correo: " + rs.getString("correo"));
            System.out.println("Contraseña: " + rs.getString("contrasena"));
            System.out.println("------------------------");
        }

    } catch (Exception e) {
        System.out.println("❌ Error: " + e);
    }
    }
    
    public void actualizar(int id, Usuario u) {
    try {
        Connection conn = Conexion.conectar();

        String sql = "UPDATE usuarios SET nombre=?, correo=?, contrasena=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, u.getNombre());
        ps.setString(2, u.getCorreo());
        ps.setString(3, u.getContrasena());
        ps.setInt(4, id);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            System.out.println("✅ Usuario actualizado");
        } else {
            System.out.println("⚠ No se encontró el usuario");
        }

    } catch (Exception e) {
        System.out.println("❌ Error: " + e);
    }
    }
    
    public void eliminar(int id) {
    try {
        Connection conn = Conexion.conectar();

        String sql = "DELETE FROM usuarios WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, id);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            System.out.println("✅ Usuario eliminado");
        } else {
            System.out.println("⚠ No se encontró el usuario");
        }

    } catch (Exception e) {
        System.out.println("❌ Error: " + e);
    }
}
}


