package Part1;
import java.util.Scanner;
public class no7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double r = 6371.01;
        double x1in = scan.nextDouble();
        double y1in = scan.nextDouble();
        double x2in = scan.nextDouble();
        double y2in = scan.nextDouble();

        double x1 = Math.toRadians(x1in);
        double y1 = Math.toRadians(y1in);
        double x2 = Math.toRadians(x2in);
        double y2 = Math.toRadians(y2in);
        double ycmt = y1 - y2;
        double compt1 = Math.sin(x1) * Math.sin(x2);
        double compt2 = Math.cos(x1) * Math.cos(x2) * Math.cos(ycmt);
        double d = r * Math.acos(compt1 + compt2);
        System.out.println(d);
    }
}
