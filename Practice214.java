import java.util.ArrayList;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<String>();

        for (int i = 0; i < 3; i++) {
            names.add(sc.next());
        }

        // Remove the first element
        names.remove(0);

        // Print the updated list
        System.out.println(names);

        sc.close();
    }
}
