
import java.util.ArrayList;
import java.util.Scanner;

class Practice221 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> marks = new ArrayList<Integer>();

        for (int i = 0; i < 3; i++) {
            marks.add(sc.nextInt());
        }

        int count = 0;

        for (int i = 0; i < marks.size(); i++) {
            if (marks.get(i) >= 50) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
