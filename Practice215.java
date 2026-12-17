
import java.util.ArrayList;
import java.util.Scanner;

class Practice215 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<String>();

        for (int i = 0; i < 3; i++) {
            names.add(sc.next());
        }

        String searchName = sc.next();

        // Check whether the student exists
        System.out.println(names.contains(searchName));

        sc.close();
    }
}
