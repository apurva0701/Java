
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Practice238 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<String>();

        for (int i = 0; i < 3; i++) {
            names.add(sc.next());
        }

        String target = sc.next();

        Iterator<String> it = names.iterator();

        while (it.hasNext()) {
            String name = it.next();

            if (name.equals(target)) {
                it.remove();
                break;
            }
        }

        System.out.println(names);

        sc.close();
    }
}
