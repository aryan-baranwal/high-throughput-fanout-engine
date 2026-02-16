
package metrics;

import java.util.concurrent.atomic.AtomicLong;

public class Metrics {
    public static final AtomicLong processed = new AtomicLong();
    public static final AtomicLong success = new AtomicLong();
    public static final AtomicLong failure = new AtomicLong();
}
