import java.util.ArrayList;
import java.util.List;

public class Gerente{
    //Criar as classes, cliente, conta, gerente.
    private String nome;
    private String cpf; 
    private String senha;
    private List<Conta> contasGerenciadas;

    public Gerente(String nome, String cpf, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.senha = senha;
        this.contasGerenciadas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public String getSenha() {
        return senha;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    public List<Conta> getContasGerenciadas() {
        return contasGerenciadas;
    }

    // Método 1: Cadastrar uma nova conta sob gerenciamento deste gerente
    public void cadastrarConta(Conta conta) {
        if (conta != null && !contasGerenciadas.contains(conta)) {
            conta.setGerente(this);
            contasGerenciadas.add(conta);
            System.out.println("Conta " + conta.getNumero() + " cadastrada sob gerenciamento de " + nome);
        }
    }

    // Método 2: Listar todas as contas gerenciadas
    public void listarContasGerenciadas() {
        if (contasGerenciadas.isEmpty()) {
            System.out.println("Gerente " + nome + " não gerencia nenhuma conta.");
        } else {
            System.out.println("\n=== Contas gerenciadas por " + nome + " ===");
            for (Conta conta : contasGerenciadas) {
                System.out.println("  - Conta: " + conta.getNumero() + " | Saldo: R$ " + 
                    String.format("%.2f", conta.getSaldo()) + " | Status: " + conta.getStatus());
            }
        }
    }

    // Método 3: Calcular o total de saldo sob gerenciamento
    public double calcularSaldoTotalGerenciado() {
        double saldoTotal = 0;
        for (Conta conta : contasGerenciadas) {
            saldoTotal += conta.getSaldo();
        }
        return saldoTotal;
    }

    // Método adicional: Exibir dados completos do gerente
    public void mostrarDados() {
        System.out.println("\n=== DADOS DO GERENTE ===");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Quantidade de contas gerenciadas: " + contasGerenciadas.size());
        System.out.println("Saldo total gerenciado: R$ " + String.format("%.2f", calcularSaldoTotalGerenciado()));
        listarContasGerenciadas();
    }
}