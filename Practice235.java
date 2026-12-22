
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

class Practice235 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Deque<String> actions = new ArrayDeque<String>();

        actions.push(sc.next());
        actions.push(sc.next());

        System.out.println(actions.pop());
        System.out.println(actions.pop());

        sc.close();
    }
}
