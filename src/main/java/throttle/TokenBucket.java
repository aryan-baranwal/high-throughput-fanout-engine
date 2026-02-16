
package throttle;

public class TokenBucket {

    private final long capacity;
    private final long refillRate;
    private long tokens;
    private long lastRefillTime;

    public TokenBucket(long ratePerSec) {
        this.capacity = ratePerSec;
        this.refillRate = ratePerSec;
        this.tokens = capacity;
        this.lastRefillTime = System.nanoTime();
    }

    public synchronized void acquire() {
        refill();
        while (tokens <= 0) {
            refill();
        }
        tokens--;
    }

    private void refill() {
        long now = System.nanoTime();
        long seconds = (now - lastRefillTime) / 1_000_000_000;
        if (seconds > 0) {
            tokens = Math.min(capacity, tokens + seconds * refillRate);
            lastRefillTime = now;
        }
    }
}
