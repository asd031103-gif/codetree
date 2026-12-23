import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        int mid = 0;

        if ((A >= B && B >= C) || (C >= B && B >= A)){
            mid = B;
        } else if ((B >= A && A >= C) || (C >= A && A >= B)) {
            mid = A;
        } else if ((A >= C && C >= B) || (B >= C && C >= A)) {
            mid = C;
        }

 
        System.out.println(mid);
    }
}