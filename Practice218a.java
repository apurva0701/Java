
import java.util.LinkedList;
import java.util.Scanner;

public class Practice218a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LinkedList<String> passengers = new LinkedList<>();

        // 1. Number of passengers
        int n = sc.nextInt();

        // 2. Accept passenger names
        for (int i = 0; i < n; i++) {
            passengers.add(sc.next());
        }

        // 3. Display all passengers
        System.out.println(passengers);

        // 4. Add passenger at beginning
        String first = sc.next();
        passengers.addFirst(first);

        // 5. Add passenger at end
        String last = sc.next();
        passengers.addLast(last);

        // 6. Remove first passenger
        passengers.removeFirst();

        // 7. Remove last passenger
        passengers.removeLast();

        // 8. Search passenger
        String search = sc.next();

        // 9. Display whether passenger exists
        System.out.println(passengers.contains(search));

        // 10. Display first passenger
        System.out.println(passengers.getFirst());

        // 11. Display last passenger
        System.out.println(passengers.getLast());

        // 12. Display total passengers
        System.out.println(passengers.size());

        // 13. Display final list
        System.out.println(passengers);

        sc.close();
    }
}
