package ClasificacionAnsiedad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL ="jdbc:sqlserver://localhost:1433;databaseName=diagnostico_ansiedad2;encrypt=false;trustServerCertificate=true;";

    private static final String USER = "usuariojava";
    private static final String PASSWORD = "12345";

    public static Connection conectar() {
        Connection conexion = null;

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            conexion = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("✔ Conexión exitosa a SQL Server.");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Error: No se encontró el driver JDBC SQLServer.");
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar: " + e.getMessage());
        }

        return conexion;
    }

}
