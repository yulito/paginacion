/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author yulia
 */
public class ConnectionDb {
    //variable estatica para generar instacia unica de la CLASE ConnectionDb (Singleton)
    private static ConnectionDb instance;
    
    //variable para conectar a la base de datos (usaremos mysql)
    private Connection connection;
    
    //credenciales de la base de datos en "final" para que funcionen como constantes
    private static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/pagination";
    private static final String USER = "root";
    private static final String PASS = "12345";
    
    //Constructor de la clase en "privado" para que no se instancie desde otra clase
    private ConnectionDb(){
        try {
            // Cargar el driver JDBC
            Class.forName(JDBC_DRIVER);
            
            // Establecer la conexión
            this.connection = DriverManager.getConnection(DB_URL, USER, PASS);
            
            System.out.println("Conexión a la base de datos establecida.");
            
        } catch (SQLException ex) {
            System.out.println("Error al conectar con la base de datos: " + ex.getMessage());
            Logger.getLogger(ConnectionDb.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            System.out.println("No se encontró el driver de la base de datos.");
            Logger.getLogger(ConnectionDb.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    /**
     * Método estático para obtener la única instancia de la clase.
     * Recuerda que public static nos permite acceder de manera directa en cualquier clase
     * Con esto evitamos instanciar en todos lados la clase ConnectionDb para generar la instancia
     * Logica: Si la instancia no existe, la crea.
     * @return La instancia de la clase Conexion.
     */
    public static ConnectionDb getInstance() {
        if (instance == null) {
            instance = new ConnectionDb();
        }
        return instance;
    }

    /**
     * Método para obtener la conexión a la base de datos.
     * @return El objeto Connection.
     */
    public Connection getConnection() {
        return this.connection;
    }
    
    /**
     * Método para cerrar la conexión.
     */
    public void closeConnection() {
        try {
            if (this.connection != null && !this.connection.isClosed()) {
                this.connection.close();
                System.out.println("Conexión a la base de datos cerrada.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(ConnectionDb.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
