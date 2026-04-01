package questao5;

public class SalariedEmployee extends Employee {
    private double salarioSemanal;

    public SalariedEmployee(String primeiroNome, String ultimoNome, String cpf, double salarioSemanal) {
        super(primeiroNome, ultimoNome, cpf);
        setSalarioSemanal(salarioSemanal);
    }

    public double getSalarioSemanal() {
        return salarioSemanal;
    }

    public void setSalarioSemanal(double salarioSemanal) {
        if (salarioSemanal < 0.0) {
            throw new IllegalArgumentException("Salario semanal deve ser maior que 0");
        }
        this.salarioSemanal = salarioSemanal;
    }

    @Override
    public double earnings() {
        return getSalarioSemanal();
    }

    @Override
    public String toString() {
        return String.format("Empregado Assalariado:\n%s\nSalário Semanal: R$ %.2f", 
                             super.toString(), getSalarioSemanal());
    }
}
