import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {

    private static final String URL = "jdbc:mysql://localhost/bd_pessoal";
    private static final String USUARIO = "root";
    private static final String SENHA = "";

    public static Connection obterConexao()
            throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.jdbc.Driver");

        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
