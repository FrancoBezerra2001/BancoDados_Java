 // Mantenha ou remova conforme a estrutura de pastas que decidimos
import java.sql.Connection;

public class App {
    public static void main(String[] args) {
        BancoDados db = new BancoDados();
        Connection conexao = Conexao.conectar();

        if (conexao != null) {
            System.out.println("--- Iniciando Tarefa usando Tabela Clientes ---");
            
            // Executa a lógica usando a tabela que já está no Cloud
            db.realizarTarefaCRUD(conexao);

            try { conexao.close(); } catch (Exception e) {}
        }
    }
}