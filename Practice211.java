import java.util.ArrayList;
import java.util.Scanner;

class Practice211 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<String> names = new ArrayList<String>();

        // Read and add names
        for (int i = 0; i < n; i++) {
            names.add(sc.next());
        }

        // Print the size of ArrayList
        System.out.println(names.size());

        sc.close();
    }
}
