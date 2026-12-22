
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

class Practice233 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Deque<String> items = new ArrayDeque<String>();

        items.addLast(sc.next());
        items.addLast(sc.next());

        System.out.println(items.pollLast());

        sc.close();
    }
}
