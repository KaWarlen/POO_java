package questao3;

public class quadrado extends quadrilatero {
    public quadrado(point a, point b, point c, point d) {
        
        super(a, b, c, d);
    }

    @Override
    public double getArea() {
        return Math.pow(getA().distanceTo(getB()), 2);
    }
    
}
