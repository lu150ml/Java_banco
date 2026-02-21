//Criar as classes, cliente, conta, gerente.
public class Conta {
    private String numero;
    private double saldo;
    private String status;
    private Gerente gerente;
    private static final double TAXA_JUROS_MENSAL = 0.01; // 1% ao mês

    public Conta(String numero, double saldo, String status, Gerente gerente) {
        this.numero = numero;
        this.saldo = saldo;
        this.status = status;
        this.gerente = gerente;
    }

    public String getNumero() {
        return numero;
    }
    
    public Double getSaldo() {
        return saldo;
    }
    
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Gerente getGerente() {
        return gerente;
    }
    
    public void setGerente(Gerente gerente) {
        this.gerente = gerente;
    }

    // Método 1: Calcular juros simples sobre o saldo
    public double calcularJurosSimples(int meses) {
        return saldo * TAXA_JUROS_MENSAL * meses;
    }

    // Método 2: Calcular juros compostos e aplicar ao saldo
    public void aplicarJurosCompostos(int meses) {
        double saldoFinal = saldo;
        for (int i = 0; i < meses; i++) {
            saldoFinal *= (1 + TAXA_JUROS_MENSAL);
        }
        double jurosAplicados = saldoFinal - saldo;
        this.saldo = saldoFinal;
        System.out.println("Juros compostos aplicados à conta " + numero + 
            ". Juros: R$ " + String.format("%.2f", jurosAplicados) + 
            " | Novo saldo: R$ " + String.format("%.2f", saldo));
    }

    // Método 3: Realizar depósito na conta
    public void depositar(double valor) {
        if (valor > 0 && "Ativa".equals(status)) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + String.format("%.2f", valor) + 
                " realizado na conta " + numero + ". Novo saldo: R$ " + 
                String.format("%.2f", saldo));
        } else {
            System.out.println("Depósito inválido. Valor deve ser positivo e conta deve estar ativa.");
        }
    }

    // Método adicional: Realizar saque na conta
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo && "Ativa".equals(status)) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + 
                " realizado na conta " + numero + ". Novo saldo: R$ " + 
                String.format("%.2f", saldo));
            return true;
        } else {
            System.out.println("Saque negado. Saldo insuficiente ou conta inativa.");
            return false;
        }
    }
}
