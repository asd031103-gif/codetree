import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String b = sc.next();
        int x = sc.nextInt();
        String y = sc.next();

        System.out.print((a >= 19 && b.equals("M")) || (x >= 19 && y.equals("M")) ? 1 : 0);
    }
}