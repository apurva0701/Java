import java.util.HashSet;
import java.util.Scanner;

class Practice224 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> ids = new HashSet<Integer>();

        // Read three integer IDs and add each one
        for (int i = 0; i < 3; i++) {
            ids.add(sc.nextInt());
        }

        // Print the number of distinct IDs
        System.out.println(ids.size());
        sc.close();
    }
}