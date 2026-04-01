public class employeeTest{
    public static void main(String[] args){
        employee e1 = new employee("Son", "Goku", 1500.0);
        employee e2 = new employee("João", "Jonas", 1500.0);

        System.out.println("Salário anual de " + e1.getPrimeiroNome() + " " + e1.getUltimoNome() + ": " + (e1.getSalarioMensal() * 12));

        System.out.println("Salário anual de " + e2.getPrimeiroNome() + " " + e2.getUltimoNome() + ": " + (e2.getSalarioMensal() * 12));

        e1.setSalarioMensal(1650.0);
        e2.setSalarioMensal(1650.0);

         System.out.println("Salário anual de " + e1.getPrimeiroNome() + " " + e1.getUltimoNome() + ": " + (e1.getSalarioMensal() * 12));

        System.out.println("Salário anual de " + e2.getPrimeiroNome() + " " + e2.getUltimoNome() + ": " + (e2.getSalarioMensal() * 12));

        e1.setSalarioMensal(-650.0);
    }
}