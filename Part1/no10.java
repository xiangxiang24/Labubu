package Part1;
import java.util.Scanner;
public class no10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String social = scan.nextLine();
        boolean valid = social.matches("\\d{3}-\\d{2}-\\d{4}"); //.mathches(String)
        System.out.print(social + " ");
        System.out.print(valid ? "is a valid social security number" : "is an invalid social security number");
        
    }
}
