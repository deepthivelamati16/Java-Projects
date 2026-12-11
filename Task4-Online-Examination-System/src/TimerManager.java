import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class TimerManager implements AutoCloseable {
    private final ScheduledExecutorService scheduler;
    private final AtomicBoolean running = new AtomicBoolean(false);
    private volatile int remainingSeconds;
    private final Runnable onTimeExpired;

    public TimerManager(int durationSeconds, Runnable onTimeExpired) {
        if (durationSeconds <= 0) throw new IllegalArgumentException("Duration must be positive.");
        this.remainingSeconds = durationSeconds;
        this.onTimeExpired = onTimeExpired;
        this.scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread thread = new Thread(r, "exam-countdown");
            thread.setDaemon(true);
            return thread;
        });
    }

    public void start() {
        if (!running.compareAndSet(false, true)) return;
        scheduler.scheduleAtFixedRate(() -> {
            if (!running.get()) return;
            remainingSeconds--;
            if (remainingSeconds <= 0) {
                remainingSeconds = 0;
                stop();
                onTimeExpired.run();
            } else {
                System.out.printf("%n[Time remaining: %02d:%02d] ", remainingSeconds / 60, remainingSeconds % 60);
            }
        }, 1, 1, TimeUnit.SECONDS);
    }

    public int getRemainingSeconds() { return remainingSeconds; }
    public boolean isRunning() { return running.get(); }

    public void stop() {
        if (running.getAndSet(false)) scheduler.shutdownNow();
    }

    @Override
    public void close() { stop(); }
}
