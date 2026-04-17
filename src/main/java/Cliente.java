
public class Cliente {
    // 1. Atributos (privados por segurança)
    private String nome;
    private String cpf;
    private String email;

    // 2. Construtor (Para criar o cliente com dados já preenchidos)
    
    public Cliente(String nome, String cpf, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }
    

    // 3. Getters e Setters (O VS Code pode gerar isso automático para você)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}