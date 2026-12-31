import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Practice241 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<String>();

        names.add(sc.next());
        names.add(sc.next());
        names.add(sc.next());

        Collections.reverse(names);

        System.out.println(names);

        sc.close();
    }
}