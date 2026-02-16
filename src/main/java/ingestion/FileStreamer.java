
package ingestion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.function.Consumer;

public class FileStreamer {

    public void stream(String path, Consumer<String> consumer) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                consumer.accept(line);
            }
        }
    }
}
