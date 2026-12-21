import java.util.TreeSet;
import java.util.Scanner;

class Practice229 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> values = new TreeSet<Integer>();

        // Read three integer values and add to values
        for (int i = 0; i < 3; i++) {
            values.add(sc.nextInt());
        }

        // Print the unique values using enhanced for-loop
        for (int value : values) {
            System.out.println(value);
        }

        sc.close();
    }
}