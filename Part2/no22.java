package Part2;
import java.util.Scanner;
public class no22 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double a = scan.nextDouble();
        double b = scan.nextDouble();
        double c = scan.nextDouble();
        double discri = Math.pow(b, 2) - (4 * a * c);
        double r1 = (-b + Math.sqrt(discri))/(2*a);
        double r2 = (-b - Math.sqrt(discri))/(2*a);
        double r3 = -b / (2*a);

        if (discri > 0) {
            System.out.println("The equation has two roots " + r1 + " and " + r2 + ".");
        }
        else if (discri == 0) {
            System.out.println("The equation has one root " + r3 + ".");
        }
        else {
            System.out.println("The equation has no real roots.");
        }
    }
}
