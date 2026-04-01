package questao5;

public class CommissionEmployee extends Employee {
    private double totalVendas;
    private double taxaComissao;

    public CommissionEmployee(String primeiroNome, String ultimoNome, String cpf, double totalVendas, double taxaComissao) {
        super(primeiroNome, ultimoNome, cpf);
        setTotalVendas(totalVendas);
        setTaxaComissao(taxaComissao);
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(double totalVendas) {
        if (totalVendas <= 0.0) {
            throw new IllegalArgumentException("total de vendas deve ser maior ou igual a 0");
        }
        this.totalVendas = totalVendas;
    }

    public double getTaxaComissao() {
        return taxaComissao;
    }

    public void setTaxaComissao(double taxaComissao) {
        if (taxaComissao > 0.0 && taxaComissao < 1.0) {
            this.taxaComissao = taxaComissao;
        } else {
            throw new IllegalArgumentException("taxa de comissao deve ser maior que 0 e menor que 1");
        }
    }

    @Override
    public double earnings() {
        return getTaxaComissao() * getTotalVendas();
    }

    @Override
    public String toString() {
        return String.format("empregado comissionado:\n%s\nTotal Vendas: R$ %.2f | Taxa de Comissão: %.2f", 
                             super.toString(), getTotalVendas(), getTaxaComissao());
    }
}
