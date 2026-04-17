import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BancoDados {

    public void criarTabelasIniciais(Connection conn) {
        try (Statement stmt = conn.createStatement()) {
            // 1. Criar Tabela Clientes (Adicionamos CPF e Email para bater com o Insert)
            stmt.execute("CREATE TABLE IF NOT EXISTS Clientes (" +
                         "id INT AUTO_INCREMENT PRIMARY KEY, " +
                         "nome VARCHAR(100), " +
                         "cpf VARCHAR(20), " +
                         "email VARCHAR(100))");
            System.out.println("✔ Tabela Clientes verificada/criada!");

            // 2. Criar Tabela Funcionarios
            stmt.execute("CREATE TABLE IF NOT EXISTS Funcionarios (" +
                         "id INT AUTO_INCREMENT PRIMARY KEY, " +
                         "nome VARCHAR(100), " +
                         "cargo VARCHAR(50))");
            System.out.println("✔ Tabela Funcionarios verificada/criada!");

            // 3. Criar Tabela Salarios
            stmt.execute("CREATE TABLE IF NOT EXISTS Salarios (" +
                         "id INT AUTO_INCREMENT PRIMARY KEY, " +
                         "funcionario_id INT, " +
                         "valor DECIMAL(10,2), " +
                         "data_pagamento DATE, " + 
                         "FOREIGN KEY (funcionario_id) REFERENCES Funcionarios(id))");
            System.out.println("✔ Tabela Salarios verificada/criada!");

        } catch (SQLException e) {
            System.err.println("❌ Erro ao criar tabelas: " + e.getMessage());
        }
    }
  public void realizarTarefaCRUD(Connection conn) {
    try {
        // 1. Inserir novo registro na tabela CLIENTES
        // (Adicionei um CPF fictício para bater com a estrutura que você já tem)
        String sqlInsert = "INSERT INTO Clientes (nome, cpf, email) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sqlInsert)) {
            pstmt.setString(1, "João Silva");
            pstmt.setString(2, "000.000.000-00"); 
            pstmt.setString(3, "joao@email.com");
            pstmt.executeUpdate();
            System.out.println("✅ Tarefa: Registro inserido na tabela Clientes.");
        }

        // 2. Atualizar email pelo nome
        String sqlUpdate = "UPDATE Clientes SET email = ? WHERE nome = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdate)) {
            pstmt.setString(1, "joao.atualizado@email.com");
            pstmt.setString(2, "João Silva");
            pstmt.executeUpdate();
            System.out.println("✅ Tarefa: Email atualizado na tabela Clientes.");
        }

        // 3. Consultar e Listar (Usando as colunas da sua tabela Clientes)
        String sqlSelect = "SELECT id, nome, email FROM Clientes";
        try (PreparedStatement pstmt = conn.prepareStatement(sqlSelect);
             ResultSet rs = pstmt.executeQuery()) {
            
            System.out.println("\n--- LISTAGEM DE CLIENTES (Tarefa) ---");
            while (rs.next()) {
                // Formatação exata pedida na dica da tarefa
                System.out.println("ID: " + rs.getInt("id") + 
                                   " - Nome: " + rs.getString("nome") + 
                                   " - Email: " + rs.getString("email"));
            }
            System.out.println("-------------------------------------\n");
        }

        // 4. Excluir pelo nome (para limpar o teste conforme a dica)
        String sqlDelete = "DELETE FROM Clientes WHERE nome = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sqlDelete)) {
            pstmt.setString(1, "João Silva");
            pstmt.executeUpdate();
            System.out.println("✅ Tarefa: Registro de teste removido da tabela Clientes.");
        }

    } catch (SQLException e) {
        System.err.println("❌ Erro na tarefa CRUD: " + e.getMessage());
    }
}

    public void inserirCliente(Connection conn, Cliente cliente) {
        String sql = "INSERT INTO Clientes (nome, cpf, email) VALUES (?, ?, ?)";
        // Removido o Conexao.conectar() de dentro do try, usamos a 'conn' que veio no parâmetro
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getNome());
            pstmt.setString(2, cliente.getCpf());
            pstmt.setString(3, cliente.getEmail());
            
            pstmt.executeUpdate();
            System.out.println("✅ Sucesso! Gravado na tabela Clientes.");
        } catch (SQLException e) {
            System.err.println("❌ Erro em Clientes: " + e.getMessage());
        }
    }

    public void inserirFuncionario(Connection conn, Funcionario func) {
        String sql = "INSERT INTO Funcionarios (nome, cargo) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, func.getNome());
            pstmt.setString(2, func.getCargo());
            pstmt.executeUpdate();
            System.out.println("✅ Funcionário " + func.getNome() + " salvo com sucesso!");
        } catch (SQLException e) {
            System.err.println("❌ Erro em Funcionarios: " + e.getMessage());
        }
    }

    public void inserirSalario(Connection conn, Salario sal) {
        // Ajustado para 'valor' e 'data_pagamento' para bater com o seu CREATE TABLE
        String sql = "INSERT INTO Salarios (funcionario_id, valor, data_pagamento) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, sal.getFuncionarioId());
            pstmt.setDouble(2, sal.getValorSalario());
            pstmt.setString(3, sal.getDataPagamento()); 
            
            pstmt.executeUpdate();
            System.out.println("✅ Salário registrado com sucesso!");
        } catch (SQLException e) {
            System.err.println("❌ Erro em Salarios: " + e.getMessage());
        }
    }
}