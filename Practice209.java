import java.util.ArrayList;
import java.util.Scanner;

class Practice209 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<String> names = new ArrayList<String>();

        // Read names and add each to names
        for (int i = 0; i < n; i++) {
            names.add(sc.next());
        }

        // Print each name
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        sc.close();
    }
}
