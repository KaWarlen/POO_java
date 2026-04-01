package questao5;

public class TestEmployee {
    public static void main(String[] args) {
        SalariedEmployee salariedEmployee = new SalariedEmployee(
                "Lucas", "Silva", "111.111.111-11", 1200.00);
        
        HourlyEmployee hourlyEmployee = new HourlyEmployee(
                "Ana", "Souza", "222.222.222-22", 20.00, 45); // 40h + 5h extras
        
        CommissionEmployee commissionEmployee = new CommissionEmployee(
                "Carlos", "Mendes", "333.333.333-33", 10000.00, 0.08); // 8% sobre R$10.000
        
        BasePlusCommissionEmployee basePlusCommissionEmployee = new BasePlusCommissionEmployee(
                "Marina", "Ribeiro", "444.444.444-44", 8000.00, 0.05, 500.00); // R$500 + 5% sobre R$8.000

        Employee[] empregados = new Employee[4];
        empregados[0] = salariedEmployee;
        empregados[1] = hourlyEmployee;
        empregados[2] = commissionEmployee;
        empregados[3] = basePlusCommissionEmployee;

        
        for (Employee currentEmployee : empregados) {
            System.out.println(currentEmployee.toString());
            System.out.printf("Ganho Total: R$ %.2f\n", currentEmployee.earnings());
        }
    }
}
