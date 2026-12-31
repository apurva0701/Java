import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Practice239 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> marks = new ArrayList<Integer>();

        for (int i = 0; i < n; i++) {
            marks.add(sc.nextInt());
        }

        Collections.sort(marks);

        System.out.println(marks);

        sc.close();
    }
}