
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

class Practice230 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Queue<String> tickets = new ArrayDeque<String>();

        for (int i = 0; i < n; i++) {
            tickets.offer(sc.next());
        }

        while (!tickets.isEmpty()) {
            System.out.println(tickets.poll());
        }

        sc.close();
    }
}
