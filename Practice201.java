import java.util.Scanner;

class TaskWorker extends Thread {
    private int count;

    TaskWorker(int count) {
        this.count = count;
    }

    public void run() {
        for (int i = 1; i <= count; i++) {
            System.out.println("Processed task " + i);
        }
    }
}

class Practice201 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        TaskWorker worker = new TaskWorker(n);
        worker.start();

        sc.close();
    }
}
