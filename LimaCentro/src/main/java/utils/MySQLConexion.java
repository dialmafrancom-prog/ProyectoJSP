	package utils;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;

	public class MySQLConexion {

	    private static final String URL =
	            "jdbc:mysql://localhost:3306/bd_ferreteria_limacentro?useSSL=false&serverTimezone=America/Lima"
	            + "?useSSL=false"
	            + "&allowPublicKeyRetrieval=true"
	            + "&serverTimezone=UTC";

	    private static final String USUARIO = "root";

	    private static final String CLAVE = "200498";

	    public static Connection getConexion() {

	        Connection conexion = null;

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            conexion = DriverManager.getConnection(
	                    URL,
	                    USUARIO,
	                    CLAVE
	            );

	            System.out.println(
	                    "Conexión exitosa con la base de datos dbCursos."
	            );

	        } catch (ClassNotFoundException e) {

	            System.out.println(
	                    "Error: no se encontró el driver de MySQL."
	            );

	            e.printStackTrace();

	        } catch (SQLException e) {

	            System.out.println(
	                    "Error de conexión con la base de datos."
	            );

	            System.out.println(
	                    "Detalle: " + e.getMessage()
	            );
	        }

	        return conexion;
	    }

	    public static void closeConexion(Connection conexion) {

	        if (conexion != null) {

	            try {

	                conexion.close();

	                System.out.println(
	                        "Conexión cerrada correctamente."
	                );

	            } catch (SQLException e) {

	                System.out.println(
	                        "Error al cerrar la conexión: "
	                        + e.getMessage()
	                );
	            }
	        }
	    }
	}
