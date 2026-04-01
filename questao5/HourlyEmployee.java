package questao5;

public class HourlyEmployee extends Employee {
    private double valorHora;
    private double horasEmTrabalho;

    public HourlyEmployee(String primeiroNome, String ultimoNome, String cpf, double valorHora, double horasEmTrabalho) {
        super(primeiroNome, ultimoNome, cpf);
        setValorHora(valorHora);
        setHorasEmTrabalho(horasEmTrabalho);
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        if (valorHora < 0.0) {
            throw new IllegalArgumentException("Valor da hora deve ser maior que 0");
        }
        this.valorHora = valorHora;
    }

    public double getHorasEmTrabalho() {
        return horasEmTrabalho;
    }

    public void setHorasEmTrabalho(double horasEmTrabalho) {
        if (horasEmTrabalho < 0.0 || horasEmTrabalho > 168.0) {
            throw new IllegalArgumentException("Horas trabalhadas deve ser maior ou igual a 0 e menor ou igual a 168");
        }
        this.horasEmTrabalho = horasEmTrabalho;
    }

    @Override
    public double earnings() {
        if (getHorasEmTrabalho() <= 40) {
            return getValorHora() * getHorasEmTrabalho();
        } else {
            return 40 * getValorHora() + (getHorasEmTrabalho() - 40) * getValorHora() * 1.5;
        }
    }

    @Override
    public String toString() {
        return String.format("Empregado Horista:\n%s\nValor Hora: R$ %.2f | Horas Trabalhadas: %.2f", 
                             super.toString(), getValorHora(), getHorasEmTrabalho());
    }
}
