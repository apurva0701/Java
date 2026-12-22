
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

class Practice232 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String urgent = sc.next();
        String regular1 = sc.next();
        String regular2 = sc.next();

        Deque<String> tasks = new ArrayDeque<String>();

        tasks.addLast(regular1);
        tasks.addLast(regular2);

        tasks.addFirst(urgent);

        while (!tasks.isEmpty()) {
            System.out.println(tasks.removeFirst());
        }

        sc.close();
    }
}
