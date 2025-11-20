package Part3;
import java.util.Scanner;
public class no111 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int countP = 0;
        int countN = 0;
        int count = 0;
        double sum = 0;
        double avg = 0;
        
        while (true) {
            double num = scan.nextDouble();
            if (num == 0) break;
            if (num > 0) {
                countP++;
            }
            else {
                countN++;
            }
            count++;
            sum+=num;
        }
        avg = sum / count;
        System.out.println("The number of positive is " + countP);
        System.out.println("The number of negative is " + countN);
        System.out.println("The total is " + sum + "\n" + "The average is " + avg);
    }
}
