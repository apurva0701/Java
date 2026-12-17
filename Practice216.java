
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

class Practice216 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String first = sc.next();
        String second = sc.next();
        String newTask = sc.next();

        List<String> jobs = new LinkedList<String>();

        jobs.add(first);
        jobs.add(second);

        // Insert new task at index 1
        jobs.add(1, newTask);

        // Remove element at index 0
        jobs.remove(0);

        // Print updated list
        System.out.println(jobs);

        sc.close();
    }
}
