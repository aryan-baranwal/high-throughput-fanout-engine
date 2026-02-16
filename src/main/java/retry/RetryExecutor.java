
package retry;

public class RetryExecutor {

    public static void execute(Runnable task) {
        int attempts = 0;
        long delay = 100;
        while (attempts < 3) {
            try {
                task.run();
                return;
            } catch (Exception e) {
                attempts++;
                try { Thread.sleep(delay); } catch (InterruptedException ignored) {}
                delay *= 2;
            }
        }
        throw new RuntimeException("Max retries exceeded");
    }
}
