import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String AAA = sc.next();

        if ("S".equals(AAA)) {
        System.out.println("Superior");
        } else if ("A".equals(AAA)) {
        System.out.println("Excellent");
        } else if ("B".equals(AAA)) {
        System.out.println("Good");
        } else if ("C".equals(AAA)) {
        System.out.println("Usually");
        } else if ("D".equals(AAA)) {
        System.out.println("Effort");
        } else { 
            System.out.println("Failure");
        }
        
    }
}