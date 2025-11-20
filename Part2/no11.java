package Part2;
import java.util.Scanner;
public class no11 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String day = "";
        int num = scan.nextInt();
        int dayaf = scan.nextInt();
        scan.close();
        int sum = num + dayaf;
        int mod = sum % 7;
        switch (mod) {
            case 0:
                day = "Sunday";
                break;
            case 1:
                day = "Monday";
                break;
            case 2:
                day = "Tuesday";
                break;
            case 3:
                day = "Wednesday";
                break;
            case 4:
                day = "Thursday";
                break;
            case 5:
                day = "Friday";
                break;
            case 6:
                day = "Saturnday";
                break;
        }
        System.out.println(day);
    }
}
