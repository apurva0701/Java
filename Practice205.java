
import java.util.Scanner;

class Counter {
    private int value = 0;

    synchronized void increment() {
        value++;
    }

    synchronized int getValue() {
        return value;
    }
}

class CounterWorker extends Thread {
    private Counter counter;
    private int times;

    CounterWorker(Counter counter, int times) {
        this.counter = counter;
        this.times = times;
    }

    public void run() {
        for (int i = 0; i < times; i++) {
            counter.increment();
        }
    }
}

class Practice205 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Counter shared = new Counter();

        CounterWorker t1 = new CounterWorker(shared, n);
        CounterWorker t2 = new CounterWorker(shared, n);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Total: " + shared.getValue());

        sc.close();
    }
}
