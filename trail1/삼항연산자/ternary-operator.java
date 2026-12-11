import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String x = "pass";
        String y = "failure";

        String result = (a == 100) ? x : y;



        System.out.println(result);
    }
}