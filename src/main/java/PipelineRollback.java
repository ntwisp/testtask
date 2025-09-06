import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class PipelineRollback {

    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<String> queueA = new LinkedBlockingQueue<>();
        BlockingQueue<String> queueB = new LinkedBlockingQueue<>();
        BlockingQueue<String> queueC = new LinkedBlockingQueue<>();

        new Thread(() -> {
            try {
                while (true) {
                    String task = queueA.take();
                    task += " -> A";
                    queueB.put(task);
                }
            } catch (InterruptedException ignored) {}
        }).start();

        new Thread(() -> {
            try {
                while (true) {
                    String task = queueB.take();
                    if (task.contains("rollbackB")) {
                        System.out.println("Stage B: откат в A -> " + task);
                        queueA.put(task.replace("rollbackB","fixedB"));
                    } else {
                        task += " -> B";
                        queueC.put(task);
                    }
                }
            } catch (InterruptedException ignored) {}
        }).start();

        new Thread(() -> {
            try {
                while (true) {
                    String task = queueC.take();
                    if (task.contains("rollbackC")) {
                        System.out.println("Stage C: откат в B -> " + task);
                        queueB.put(task.replace("rollbackC","fixedC"));
                    } else {
                        task += " -> C (done)";
                        System.out.println("DONE: " + task);
                    }
                }
            } catch (InterruptedException ignored) {}
        }).start();

        queueA.put("task-1");
        queueA.put("task-rollbackB");
        queueA.put("task-rollbackC");
    }
}