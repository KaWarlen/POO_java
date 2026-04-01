package questao2;

public class DataTest {
    public static void main(String[] args) {
            Data data = new Data(15, 8, 2023);
            System.out.println(data.mostrarData());

            data.setDia(29);
            data.setMes(04);
            data.setAno(2006);
            System.out.println(data.mostrarData());

            // Testando valores inválidos
            // data.setDia(32); // Deve lançar exceção
            // data.setMes(13); // Deve lançar exceção
            // data.setAno(-1); // Deve lançar exceção
        
    }
}
