package main;
import java.sql.*;
public class Conexion {
    static String url = "jdbc:mysql://localhost:3306/ejemplo1";
    static String user = "root";
    static String pass = "123456789";
    
    public Connection getConexion(){
        Connection conx = null;
        // bloque try
        // Aquí se coloca el codígo que puede generar un error
        try {
            /*
            DriverManager intenta establecer la conexión con MySQL
            // Se envia 3 datos
            url: direccion de la BASE DE DATOS
            user: Usuario de MySQL
            pass: Contraseña de Workbench para que pueda acceder
            */
            conx = (Connection)DriverManager.getConnection(url,user,pass);
            // Si la conexión fue exitosa
            System.out.println("Conexion establecida");
            // BLOQUE CATCH  
            // SE EJECUTA SI OCURRE UN ERROR EN LA CONEXION
        } catch (SQLException e) {
            //MUESTRA UN MENSAJE QUE HUBO ERROR;
            System.out.println("Error en la conexión");
        }
        // DEVUELVE LA CONEXION
        // SI FUE EXITOSA , DEVUELVE EL OBJETO CONX
        // SI HUBO ERROR , DEVUELVE NULL
        return conx;
    }
}
