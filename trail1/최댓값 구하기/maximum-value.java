import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = a;

        if (b > c) {
            if (max > b) {
                max = a;
            } else {
                max = b;
            }
        } else {
            if (max > c) {
                max = a;
            } else {
                max = c;
            }
        }

        System.out.println(max);
    }
}