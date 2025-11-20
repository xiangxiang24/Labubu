package Part3;
import java.util.Scanner;
public class no666 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int oc = 0;
        String BB = "";
        while (num != 0) {
            oc = num % 8;
            BB = oc + BB;
            num = num / 8;
        }
        System.out.print(BB);
    }
}
