package Questoes.Questao04;

import static java.lang.Math.PI;

public final class GeometryCalculator {

    static final double Pi = PI;

    public static class AreaDoCirculo {
        double radius;
        double A = Pi * (radius * radius);
        }

    public static class AreaDoRetangulo {
        double heigth;
        double width;
        double A = width * heigth;
    }
    public static class AreaDoTriangulo {
        double base;
        double heigth;
        double A = base * heigth / 2;
    }
    public static class PerimetroDoCirculo {
        double radius;
        double P = 2 * Pi * radius;
    }

    public boolean isValidtriangle(double a, double b, double c){
        if (a <= 0 || b <= 0 || c <=0){
            return false;
        }else if(a + b > c){
            return true;
        } else if(a + c > b){
            return true;
        } else if(b + c > a){
            return true;
        } else {
            return false;
        }
    }
}




