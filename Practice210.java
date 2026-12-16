import java.util.ArrayList;
import java.util.Scanner;

class Practice210 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<String> names = new ArrayList<String>();

        // Add n names
        for (int i = 0; i < n; i++) {
            names.add(sc.next());
        }

        // Print only the first element
        System.out.println(names.get(0));

        sc.close();
    }
}
