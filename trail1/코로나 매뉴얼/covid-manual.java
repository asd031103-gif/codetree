import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String q = sc.next();
        int w = sc.nextInt();
        String e = sc.next();
        int r = sc.nextInt();
        String t = sc.next();
        int z = sc.nextInt();

        int A = 0;
        int B = 0;
        int C = 0;
        int D = 0;


        if (q.equals("Y")) {
            if (w >= 37) {
                A+=1;
            } else {
                C+=1;
            }
        } else {
            if (w < 37) {
                D +=1;
            } else {
                B +=1;
            }
        }

                if (e.equals("Y")) {
            if (r >= 37) {
                A+=1;
            } else {
                C+=1;
            }
        } else {
            if (r < 37) {
                D +=1;
            } else {
                B +=1;
            }
        }

                if (t.equals("Y")) {
            if (z >= 37) {
                A+=1;
            } else {
                C+=1;
            }
        } else {
            if (z < 37) {
                D +=1;
            } else {
                B +=1;
            }
        }

        if (A >= 2) {
            System.out.println("E");
        } else {
            System.out.println("N");
        }



    }
}