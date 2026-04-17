public class Salario {
    private int funcionarioId; 
    private double valorSalario;
    private String dataPagamento;

    // 1. Construtor Vazio (Boa prática para evitar erros de compilação)
    public Salario() {
    }

    // 2. Construtor Completo
    public Salario(int funcionarioId, double valorSalario, String dataPagamento) {
        this.funcionarioId = funcionarioId;
        this.valorSalario = valorSalario;
        this.dataPagamento = dataPagamento;
    }

    // 3. Getters (Para o BancoDados conseguir ler e salvar no SQL)
    public int getFuncionarioId() { return funcionarioId; }
    public double getValorSalario() { return valorSalario; }
    public String getDataPagamento() { return dataPagamento; }

    // 4. Setters (Para permitir alteração dos dados se necessário)
    public void setFuncionarioId(int funcionarioId) { this.funcionarioId = funcionarioId; }
    public void setValorSalario(double valorSalario) { this.valorSalario = valorSalario; }
    public void setDataPagamento(String dataPagamento) { this.dataPagamento = dataPagamento; }
}
