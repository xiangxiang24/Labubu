package Part2;
import java.util.Scanner;
public class no44 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int year = scan.nextInt();
        int m = scan.nextInt(); // the month
        int q = scan.nextInt(); // the day of the month
        String ans = "";
        
        if (m == 1) {
            m = 13;
            year--;
        }
        else if (m == 2) {
            m = 14;
            year--;
        }
        int j = year / 100; // century
        int k = year % 100; // year
        
        int h = (q + ((26 * (m + 1))/10) + k + (k / 4) + (j / 4) + (5 * j)) % 7;//the day of week
        switch (h) {
            case 1:
                ans = "Sunday";
                break;
            case 2:
                ans = "Monday";
                break;
            case 3:
                ans = "Tuesday";
                break;
            case 4:
                ans = "Wednesday";
                break;
            case 5:
                ans = "Thursday";
                break;
            case 6:
                ans = "Friday";
                break;
            case 0:
                ans = "Saturday";
                break;
        }
        System.out.println(ans);
    }
}
