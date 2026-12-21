
import java.util.HashSet;
import java.util.Scanner;

class Practice223 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        HashSet<Integer> ids = new HashSet<Integer>();

        for (int i = 0; i < n; i++) {
            ids.add(sc.nextInt());
        }

        System.out.println(ids.size());

        sc.close();
    }
}
