public class Funcionario {
    private int id;
    private String nome;
    private String cargo;

    // Construtor padrão (vazio) - Boa prática em ADS
    public Funcionario() {
    }

    // Construtor principal
    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    // Getters
    public String getNome() { return nome; }
    public String getCargo() { return cargo; }
    public int getId() { return id; }

    // Setters
    public void setNome(String nome) { this.nome = nome; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public void setId(int id) { this.id = id; }
}