import java.util.LinkedHashSet;
import java.util.Scanner;

class Practice227 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashSet<String> names = new LinkedHashSet<String>();

        // Read and add exactly three names
        for (int i = 0; i < 3; i++) {
            names.add(sc.next());
        }

        // Print each unique name in the Set
        for (String name : names) {
            System.out.println(name);
        }

        sc.close();
    }
}