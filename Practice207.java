import java.util.ArrayList;
import java.util.Scanner;

class Practice207 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String first = sc.next();
        String second = sc.next();

        ArrayList<String> names = new ArrayList<String>();

        names.add(first);
        names.add(second);

        System.out.println(names);

        sc.close();
    }
}
