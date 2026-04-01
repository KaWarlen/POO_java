package questao3;

public class paralelogramo extends quadrilatero {

    public paralelogramo(point a, point b, point c, point d) {
        super(a, b, c, d); // Chama o construtor da classe pai (Quadrilatero)
    }

    @Override
    public double getArea() {
        // Encontrando a reta AB (Ponto B - Ponto A)
        double retaABx = getB().getX() - getA().getX();
        double retaABy = getB().getY() - getA().getY();

        // Encontrando a reta AD (Ponto D - Ponto A)
        double retaADx = getD().getX() - getA().getX();
        double retaADy = getD().getY() - getA().getY();

        // area do paralelogramo
        double area = Math.abs((retaABx * retaADy) - (retaABy * retaADx));

        return area;
    }
}
