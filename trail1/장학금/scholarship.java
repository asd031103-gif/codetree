import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        if (x >= 90) {
            if (y >= 95) {
                System.out.print("100000");
            } else if (y >= 90) {
                System.out.print("50000");
            } else {
                System.out.print("0");
            }
        } else {
            System.out.print("0");
        }
    }
}