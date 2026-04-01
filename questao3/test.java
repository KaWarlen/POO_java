package questao3;

public class test {
    public static void main(String[] args) {
        /*  quadrado teste
        l=3
        */
        point qA = new point(0, 0);
        point qB = new point(3, 0);
        point qC = new point(3, 3);
        point qD = new point(0, 3);
        quadrilatero quadrado = new quadrado(qA, qB, qC, qD);
        System.out.println("area do quadrado: " + quadrado.getArea());

        /*  retangulo
        b=4
        h=3
        area = b*h
        */
        point rA = new point(0, 0);
        point rB = new point(4, 0);
        point rC = new point(4, 3);
        point rD = new point(0, 3);
        quadrilatero retangulo = new retangulo(rA, rB, rC, rD);
        System.out.println("area do retangulo: " + retangulo.getArea());
        

        /* paralelogramo
        AB=(4,0) 
        AD=(1,3)
        area = |(4*3) - (0*1)|
        */

        point pA = new point(0, 0);
        point pB = new point(4, 0);
        point pC = new point(5, 3);
        point pD = new point(1, 3);
        quadrilatero paralelogramo = new paralelogramo(pA, pB, pC, pD);
        System.out.println("area do paralelogramo: " + paralelogramo.getArea());
        

        /* trapezio
        BASE MAIOR AB=4
        base menor CD=3
        Altura BC=3
        Area = (4+3)*3/2
        */
        point tA = new point(0, 0);
        point tB = new point(4, 0);
        point tC = new point(4, 3);
        point tD = new point(1, 3);
        quadrilatero trapezio = new trapezio(tA, tB, tC, tD);
        System.out.println("Área do Trapézio: " + trapezio.getArea());
        
    }
}
