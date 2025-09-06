public class DeadlockExample {

    private static final Object LOCK1 = new Object();
    private static final Object LOCK2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (LOCK1) {
                System.out.println("Thread1: держу LOCK1");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (LOCK2) {
                    System.out.println("Thread1: держу LOCK2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (LOCK2) {
                System.out.println("Thread2: держу LOCK2");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (LOCK1) {
                    System.out.println("Thread2: держу LOCK1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}