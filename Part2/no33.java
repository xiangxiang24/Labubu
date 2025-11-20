package Part2;
import java.util.Scanner;
public class no33 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();
        String one = Integer.toString(a);
        String two = Integer.toString(b);
        String three = Integer.toString(c);
        String sum1 = one + two + three;
        String sum2 = three + two + one;
        if (sum1.equals(sum2)) {
            System.out.println(sum1 + " is a parlindrome.");
        }
        else {
            System.out.println(sum1 + " is NOT a parlindrome.");
        }
    }
}
