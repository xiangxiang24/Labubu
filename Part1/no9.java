package Part1;
import java.util.Scanner;
public class no9 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int decvalue = scan.nextInt();
        String hex = Integer.toHexString(decvalue).toUpperCase();
        System.out.println(hex);
        //matches
        String text = "234-54";
        System.out.println(text.matches("\\d{3}-\\d{2}"));
    }
}
