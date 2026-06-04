package march4;

public class Qno4 {
    public static void main(String[] args) {
        double a1 = 100, b1 = 100, c1 = 100;
        double s = (a1 + b1 + c1) / 2;
        System.out.println("Semiperimeter: " + s);
        
        double area = Math.sqrt(s * (s - a1) * (s - b1) * (s - c1));
        System.out.println("Area of the triangle: " + area);
    }
}
