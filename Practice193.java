import java.util.Scanner;

class Practice193 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int index = sc.nextInt();
        int[] values = { 10, 20, 30, 40 };

        try {
            System.out.println("Value: " + values[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }

        System.out.println("Access finished");

        sc.close();
    }
}
