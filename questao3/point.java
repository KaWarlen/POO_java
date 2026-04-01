package questao3;

public class point {
    private double x;
    private double y;

    public point(double x, double y){
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
    public boolean equals(point other) {
        return this.x == other.x && this.y == other.y;
    }

    public double distanceTo(point other) {
        return Math.sqrt(Math.pow(other.x - this.x, 2) + Math.pow(other.y - this.y, 2));
    }

    public String toString() {
        return String.format("point(%.2f, %.2f)", x, y);
    }
}