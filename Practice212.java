import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Practice212 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> courses = new ArrayList<String>();

        for (int i = 0; i < 3; i++) {
            courses.add(sc.next());
        }

        int changeIndex = sc.nextInt();
        String newCourse = sc.next();
        int removeIndex = sc.nextInt();

        // Replace the course
        courses.set(changeIndex, newCourse);

        // Remove the course
        courses.remove(removeIndex);

        // Print updated list
        System.out.println(courses);

        sc.close();
    }
}
