
import java.util.ArrayList;
import java.util.Scanner;

class Pratice222 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<Integer>();

        for (int i = 0; i < 3; i++) {
            numbers.add(sc.nextInt());
        }

        int value = sc.nextInt();

        numbers.remove(Integer.valueOf(value));

        System.out.println(numbers);

        sc.close();
    }
}
