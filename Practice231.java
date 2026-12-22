
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

class Practice231 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Queue<String> customers = new ArrayDeque<String>();

        customers.offer(sc.next());
        customers.offer(sc.next());

        System.out.println(customers.poll());
        System.out.println(customers.poll());

        sc.close();
    }
}
