public class employee {
    private String primeiroNome;
    private String ultimoNome;
    private Double salarioMensal;

    public employee(String primeiroNome, String ultimoNome, Double salarioMensal){
        if (salarioMensal < 0.0){
            throw new IllegalArgumentException("Salário mensal deve ser maior ou igual a 0.0");
        }
        else{
        this.primeiroNome = primeiroNome;
        this.ultimoNome = ultimoNome;
        this.salarioMensal = salarioMensal;
        }
    }

    public String getPrimeiroNome() {
        return primeiroNome;
    }

    public Double getSalarioMensal() {
        return salarioMensal;
    }

    public String getUltimoNome() {
        return ultimoNome;
    }

    public void setPrimeiroNome(String primeiroNome) {
        this.primeiroNome = primeiroNome;
    }

    public void setUltimoNome(String ultimoNome) {
        this.ultimoNome = ultimoNome;
    }

    public void setSalarioMensal(Double salarioMensal) {
        if (salarioMensal < 0.0){
            throw new IllegalArgumentException("Salário mensal deve ser maior ou igual a 0.0");
        }
        this.salarioMensal = salarioMensal;
    }
}