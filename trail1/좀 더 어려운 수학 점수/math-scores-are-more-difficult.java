import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();

        if (a > x) {
            System.out.print("A");
        } else if (a == x && b > y) {
            System.out.print("A");
        } else if (a == x && y > b) {
            System.out.print("B");
            } else if (a < x) {
                System.out.print("B");
            }
        }
}