import java.util.Scanner;

class OrderTask implements Runnable {
    private int count;

    OrderTask(int count) {
        this.count = count;
    }

    public void run() {
        for (int i = 1; i <= count; i++) {
            System.out.println("Order " + i + " processed");
        }
    }
}

class Practice203 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        OrderTask task = new OrderTask(n);

        Thread t = new Thread(task);
        t.start();

        sc.close();
    }
}
