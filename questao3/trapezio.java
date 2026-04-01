package questao3;

public class trapezio extends quadrilatero {

    public trapezio(point a, point b, point c, point d) {
        super(a, b, c, d);
    }

    @Override
    public double getArea() {
        // Base maior: distância de A até B
        // Base menor: distância de C até D
        
        double baseMaior = getA().distanceTo(getB());
        double baseMenor = getC().distanceTo(getD());
        double altura = getB().distanceTo(getC());
        
        return ((baseMaior + baseMenor) / 2) * altura;
    }
}
