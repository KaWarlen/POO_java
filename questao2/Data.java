package questao2;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        if (dia < 1 || dia > 31){
            throw new IllegalArgumentException("Dia inválido: " + dia);
        }
        if (mes < 1 || mes > 12){
            throw new IllegalArgumentException("Mês inválido: " + mes);
        }
        if (ano < 0){
            throw new IllegalArgumentException("Ano inválido: " + ano);
        }
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public int getDia() {
        return dia;
    }
    public int getMes() {
        return mes;
    }
    public int getAno() {
        return ano;
    }
    
    public void setDia(int dia) {
        if (dia < 1 || dia > 31){
            throw new IllegalArgumentException("Dia inválido: " + dia);
        }
        this.dia = dia;
    }

    public void setMes(int mes) {
        if (mes < 1 || mes > 12){
            throw new IllegalArgumentException("Mês inválido: " + mes);
        }
        this.mes = mes;
    }

    public void setAno(int ano) {
        if (ano < 0){
            throw new IllegalArgumentException("Ano inválido: " + ano);
        }
        this.ano = ano;
    }

    public String mostrarData() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
    
}
