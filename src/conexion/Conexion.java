/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

/**
 *
 * @author Usuario
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/kafira_db",
                "root",
                "root123"
            );

            System.out.println("✅ Conexión exitosa");
            return conn;

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
            return null;
        }
    }
}
