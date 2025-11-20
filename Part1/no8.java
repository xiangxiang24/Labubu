package Part1;
import java.util.Scanner;
public class no8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter an ASCII code: ");
        int num = scan.nextInt();
        char ch = (char) num;
        System.out.println("The character for ASCII code " + num + " is " + ch);
    }
}