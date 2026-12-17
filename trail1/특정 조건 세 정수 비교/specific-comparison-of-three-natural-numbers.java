import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int min =0;

        if ( b > a ) {
            min = a;
        } else {
            min =b;
        }

        if (min > c) {
            min =c;
        }

        if (min == a){
            System.out.print("1");
        } else {
            System.out.print("0");
        }

        if (a == b && b == c) { 
            System.out.print(" 1");
        } else {
            System.out.print(" 0");
        }

    }
}