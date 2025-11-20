package Part3;
import java.util.Scanner;
public class no777 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String text = scan.nextLine();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (i % 2 != 0) {
                System.out.print(ch + " ");
            }
        }
    }
}
