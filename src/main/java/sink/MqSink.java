
package sink;

import throttle.TokenBucket;
import retry.RetryExecutor;
import metrics.Metrics;

public class MqSink implements Sink {
    private final TokenBucket limiter;

    public MqSink(int rate) {
        this.limiter = new TokenBucket(rate);
    }

    public void publish(String record) {
        RetryExecutor.execute(() -> {
            limiter.acquire();
            Metrics.success.incrementAndGet();
        });
    }

    public String name() { return "MqSink"; }
}
