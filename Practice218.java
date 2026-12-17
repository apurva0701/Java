
import java.util.LinkedList;
import java.util.Scanner;

class Practice218 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LinkedList<String> tasks = new LinkedList<>();

        for (int i = 0; i < 3; i++) {
            tasks.add(sc.next());
        }

        tasks.remove(0);

        System.out.println(tasks);

        sc.close();
    }
}
