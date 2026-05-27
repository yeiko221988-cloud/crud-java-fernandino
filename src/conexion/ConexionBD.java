package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/parqueadero_fernandino";

    private static final String USUARIO = "root";

    private static final String PASSWORD = "";

    public static Connection conectar() {

        try {

            Connection conexion =
                    DriverManager.getConnection(
                            URL,
                            USUARIO,
                            PASSWORD
                    );

            System.out.println("Conexión exitosa a MySQL");

            return conexion;

        } catch (Exception e) {

            System.out.println(
                    "Error de conexión: "
                            + e.getMessage()
            );

            return null;

        }

    }

}