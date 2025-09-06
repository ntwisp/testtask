import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class MyCyclicBarrier {
    private final int parties;
    private int count;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition trip = lock.newCondition();

    public MyCyclicBarrier(int parties) {
        if (parties <= 0) throw new IllegalArgumentException();
        this.parties = parties;
        this.count = parties;
    }

    public int await(long timeout, TimeUnit unit) throws InterruptedException {
        lock.lock();
        try {
            int arrivalIndex = --count;
            if (arrivalIndex == 0) {
                count = parties;
                trip.signalAll();
                return 0;
            }

            long nanos = unit.toNanos(timeout);
            while (count != parties) {
                if (nanos <= 0L) {
                    count = parties;
                    trip.signalAll();
                    return -1;
                }
                try {
                    nanos = trip.awaitNanos(nanos);
                } catch (InterruptedException e) {
                    count = parties;
                    trip.signalAll();
                    throw e;
                }
            }
            return arrivalIndex;
        } finally {
            lock.unlock();
        }
    }
}