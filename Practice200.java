import java.util.Scanner;

class Practice200 {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();

            int square = n * n;

            System.out.println("Square: " + square);
        }

        System.out.println("Input finished");
    }
}
