package questao3;

public class retangulo extends quadrilatero {

    public retangulo(point a, point b, point c, point d) {
        super(a, b, c, d);
    }

    @Override
    public double getArea() {
        // b*h
        return getA().distanceTo(getB()) * getB().distanceTo(getC());
    }
}
