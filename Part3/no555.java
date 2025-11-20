package Part3;
import java.util.Scanner;
public class no555 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int bi = 0;
        String ans = "";
        while (num != 0) {
            bi = num % 2;
            ans = bi + ans;
            num = num / 2;
        }
        System.out.print(ans);
    }
}
