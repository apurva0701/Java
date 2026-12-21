import java.util.LinkedHashSet;
import java.util.Scanner;

class Practice226 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        LinkedHashSet<String> names = new LinkedHashSet<String>();

        // Read n names and add each to names
        for (int i = 0; i < n; i++) {
            names.add(sc.next());
        }

        // Use enhanced for-loop to print each unique name
        for (String name : names) {
            System.out.println(name);
        }

        sc.close();
    }
}