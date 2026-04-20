/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import dao.UsuarioDAO;
import modelo.Usuario;
/**
 *
 * @author Usuario
 */
public class Main {
    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = new Usuario(
            "Camilo",
            "camilo@gmail.com",
            "1234"
        );

                dao.insertar(usuario);
        dao.listar();
    
        
        Usuario usuarioActualizado = new Usuario(
            "Camilo Actualizado",
            "camilo_new@gmail.com",
            "9999"
);

        dao.actualizar(7, usuarioActualizado);
        dao.listar();
    
        dao.eliminar(5);
        dao.listar();

    }
}

