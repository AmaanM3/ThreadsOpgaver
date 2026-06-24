public class ThreadExercise1 {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread 1: " + i);

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Thread 1 blev afbrudt");
                    }
                }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 6; i <= 10; i++) {
                System.out.println("Thread 2: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Thread 2 blev afbrudt");
                }
            }
        });

        Thread t3 = new Thread(() -> {
            for (int i = 11; i <= 15; i++) {
                System.out.println("Thread 3: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Thread 3 blev afbrudt");
                }
            }
        });

        t1.start();
        t2.start();
        t3.start();
    }
}