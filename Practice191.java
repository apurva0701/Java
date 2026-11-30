import java.util.Scanner;

class Practice191 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numerator = sc.nextInt();
        int denominator = sc.nextInt();

        try {
            int quotient = numerator / denominator;
            System.out.println("Result: " + quotient);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Finished");

        sc.close();
    }
}
