
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Practice238 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<String> statuses = new ArrayList<String>();

        for (int i = 0; i < n; i++) {
            statuses.add(sc.next());
        }

        Iterator<String> it = statuses.iterator();

        while (it.hasNext()) {
            String status = it.next();

            if (status.equals("CANCELLED")) {
                it.remove();
            }
        }

        System.out.println(statuses);

        sc.close();
    }
}
