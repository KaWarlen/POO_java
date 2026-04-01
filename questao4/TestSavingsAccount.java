package questao4;

public class TestSavingsAccount {
    public static void main(String[] args) {
        SavingsAccount saver1 = new SavingsAccount(2000.00);
        SavingsAccount saver2 = new SavingsAccount(3000.00);

        SavingsAccount.modifyInterestRate(0.04);

        System.out.println("saldo das contas com taxa de 4% ao ano por 12 meses:");
        for (int i = 1; i <= 12; i++) {
            saver1.calculateMonthlyInterest();
            saver2.calculateMonthlyInterest();
            System.out.printf("Mês %2d | Saver 1: R$ %.2f | Saver 2: R$ %.2f\n", 
                 i, saver1.getSavingsBalance(), saver2.getSavingsBalance());
        }

        SavingsAccount.modifyInterestRate(0.05);
        saver1.calculateMonthlyInterest();
        saver2.calculateMonthlyInterest();

        System.out.println("\nsaldo das contas depois do ajuste para 5% ao ano:");
        System.out.printf("Mês 13 | Saver 1: R$ %.2f | Saver 2: R$ %.2f\n", 
                 saver1.getSavingsBalance(), saver2.getSavingsBalance());
    }
}
