import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private String cpf;
    private String senha;
    private List<Conta> contas;
    private boolean status;

    public Cliente(String nome, String cpf, String senha, boolean status) {
        this.nome = nome;
        this.cpf = cpf;
        this.senha = senha;
        this.contas = new ArrayList<>();
        this.status = status;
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

    public List<Conta> getContas() {
        return contas;
    }

    public boolean isStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }

    // Método 1: Adicionar uma conta ao cliente
    public void adicionarConta(Conta conta) {
        if (conta != null && !contas.contains(conta)) {
            contas.add(conta);
            System.out.println("Conta " + conta.getNumero() + " adicionada ao cliente " + nome);
        }
    }

    // Método 2: Listar todas as contas do cliente
    public void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("O cliente " + nome + " não possui contas.");
        } else {
            System.out.println("=== Contas do cliente " + nome + " ===");
            for (Conta conta : contas) {
                System.out.println("  - Conta: " + conta.getNumero() + " | Saldo: R$ " + 
                    String.format("%.2f", conta.getSaldo()) + " | Status: " + conta.getStatus());
            }
        }
    }

    // Método 3: Calcular saldo total de todas as contas
    public double calcularSaldoTotal() {
        double saldoTotal = 0;
        for (Conta conta : contas) {
            saldoTotal += conta.getSaldo();
        }
        return saldoTotal;
    }

    // mostrar os dados do cliente
    public void mostrarDados() {
        System.out.println("\n=== DADOS DO CLIENTE ===");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Status: " + (status ? "Ativo" : "Inativo"));
        System.out.println("Quantidade de contas: " + contas.size());
        System.out.println("Saldo total: R$ " + String.format("%.2f", calcularSaldoTotal()));
        listarContas();
    }
}
