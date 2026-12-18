
import java.util.ArrayList;
import java.util.Scanner;

class Practice219 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> marks = new ArrayList<Integer>();

        for (int i = 0; i < 3; i++) {
            marks.add(sc.nextInt());
        }

        int total = 0;

        for (int i = 0; i < marks.size(); i++) {
            total += marks.get(i);
        }

        System.out.println(total);

        sc.close();
    }
}
