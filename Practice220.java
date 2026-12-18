
import java.util.ArrayList;
import java.util.Scanner;

class Practice220 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> marks = new ArrayList<Integer>();

        marks.add(sc.nextInt());
        marks.add(sc.nextInt());

        System.out.println(marks.get(0));
        System.out.println(marks.get(1));

        sc.close();
    }
}
