import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String[] strArr =s.split(":");

        int h =Integer.parseInt(strArr[0]) +1;
        int m =Integer.parseInt(strArr[1]);

        System.out.printf("%d:%d",h,m);
    }
}