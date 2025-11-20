package Part3;

public class no444 {
    public static void main(String[] args) {

        for (int i = 0; i < 8; i++) {
            for (int j = 1; j < (8-i); j++) { //space left loop
                System.out.print("    ");
            }
            for (int j = 0; j <= i; j++) { //left loop
                System.out.printf("%4d", (int)Math.pow(2, j));
            }
            for (int j = i - 1; j >= 0; j--) {
                System.out.printf("%4d", (int)Math.pow(2, j));
            }
            System.out.println();
        }
    }
}
