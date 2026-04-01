package questao5;

public class BasePlusCommissionEmployee extends CommissionEmployee {
    private double salarioBase;

    public BasePlusCommissionEmployee(String primeiroNome, String ultimoNome, String cpf, 
                                      double totalVendas, double taxaComissao, double salarioBase) {
        super(primeiroNome, ultimoNome, cpf, totalVendas, taxaComissao);
        setSalarioBase(salarioBase);
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase < 0.0) {
            throw new IllegalArgumentException("Salario base deve ser maior que 0");
        }
        this.salarioBase = salarioBase;
    }

    @Override
    public double earnings() {
        return getSalarioBase() + super.earnings();
    }

    @Override
    public String toString() {
        return String.format("Empregado Base-Salariado Comissionado:\nFuncionário: %s %s\nCPF: %s\nTotal Vendas: R$ %.2f | Taxa de Comissão: %.2f\nSalário Base: R$ %.2f", 
                             getPrimeiroNome(), getUltimoNome(), getCpf(), getTotalVendas(), getTaxaComissao(), getSalarioBase());
    }
}
