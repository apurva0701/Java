
import java.util.PriorityQueue;
import java.util.Scanner;

class Practice236 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PriorityQueue<Integer> priorities = new PriorityQueue<Integer>();

        priorities.offer(sc.nextInt());
        priorities.offer(sc.nextInt());
        priorities.offer(sc.nextInt());

        while (!priorities.isEmpty()) {
            System.out.println(priorities.poll());
        }

        sc.close();
    }
}
