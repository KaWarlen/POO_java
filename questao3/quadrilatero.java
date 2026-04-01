package questao3;

public abstract class quadrilatero {
    private point a;
    private point b;
    private point c;
    private point d;
    public quadrilatero(point a, point b, point c, point d) {
        if (a.equals(d) || a.equals(c) || a.equals(b) || b.equals(c) || b.equals(d) || c.equals(d)) {
            throw new IllegalArgumentException("Os pontos devem ser distintos");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }
    public point getA() {
        return a;
    }
    public point getB() {
        return b;
    }
    public point getC() {
        return c;
    }
    public point getD() {
        return d;
    }
    public String toString() {
        return String.format("quadrilatero(%s, %s, %s, %s)", a, b, c, d);
    }

    public abstract double getArea();
}

