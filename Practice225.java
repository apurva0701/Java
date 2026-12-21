import java.util.HashSet;
import java.util.Scanner;

class Practice225 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> rolls = new HashSet<Integer>();

        // Read and add three roll numbers
        for (int i = 0; i < 3; i++) {
            rolls.add(sc.nextInt());
        }

        int target = sc.nextInt();

        // Print whether target is present
        System.out.println(rolls.contains(target));
        sc.close();
    }
}