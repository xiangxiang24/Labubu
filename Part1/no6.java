package Part1;
public class no6 {
    public static void main(String[] args) {
        int current = 312032486;
        int year = 365 * 24 * 60 * 60;
        int birth = year / 7;
        int death = year / 13;
        int im = year / 45;
        int total = ((birth - death) + im)*5;
        System.out.println((current + total));
    }
}
