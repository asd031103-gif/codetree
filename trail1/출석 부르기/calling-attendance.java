import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int name = sc.nextInt();

        if (name == 1) {
            System.out.println("John");
        }
            else if (name == 2) {
            System.out.println("Tom");
        }
            else if (name == 3) {
            System.out.println("Paul");
        }   else {
            System.out.println("Vacancy");
        }
    }
}