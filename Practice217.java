
import java.util.LinkedList;
import java.util.Scanner;

class Practice217 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String first = sc.next();
        String second = sc.next();

        LinkedList<String> tasks = new LinkedList<>();

        tasks.add(first);
        tasks.add(second);

        System.out.println(tasks);

        sc.close();
    }
}
