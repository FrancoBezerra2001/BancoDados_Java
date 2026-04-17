
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    // Certifique-se de que não há espaços antes de "jdbc"
    private static final String URL = "jdbc:mysql://gateway01.us-east-1.prod.aws.tidbcloud.com:4000/Empresa?sslMode=VERIFY_IDENTITY&enabledTLSProtocols=TLSv1.2,TLSv1.3";
    private static final String USUARIO = "QwvSm4kGi7x1ziY.root"; // Verifique se é este mesmo
    private static final String SENHA = "tTzMsz0wB6XYCoYF"; // Sua senha do TiDB

    public static Connection conectar() {
        try {
            // Linha importante para garantir que o Driver seja carregado manualmente
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver MySQL não encontrado no Maven! Verifique o pom.xml", e);
        } catch (SQLException e) {
            throw new RuntimeException("Erro de dados (Senha/User) ou Rede: " + e.getMessage(), e);
        }
    }
}
