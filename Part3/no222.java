package Part3;

public class no222 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 100; i <= 1000; i++) {
            if (i % 5 == 0 && i % 6 ==0) {
                if (count % 10 == 0) System.out.println();
                System.out.print(i + " ");
                count++;
            }
        }
    }
}
