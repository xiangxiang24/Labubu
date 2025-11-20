package Part3;
import java.util.Scanner;
public class no888 {
    public static void main(String[] agrs) {
        Scanner scan = new Scanner(System.in);
        String text = scan.nextLine();
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isUpperCase(ch)) {
                count++;
            }
        }
        System.out.print(count);
    }
}
