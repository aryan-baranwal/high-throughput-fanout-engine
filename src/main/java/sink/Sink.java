
package sink;

public interface Sink {
    void publish(String record);
    String name();
}
