
package config;

import org.yaml.snakeyaml.Yaml;
import java.io.InputStream;
import java.util.Map;

public class AppConfig {

    private final Map<String,Object> config;

    public AppConfig(String file) {
        Yaml yaml = new Yaml();
        InputStream in = getClass().getClassLoader().getResourceAsStream(file);
        config = yaml.load(in);
    }

    public String getFilePath() {
        return ((Map<String,String>)config.get("file")).get("path");
    }

    public int getRate(String sink) {
        return (Integer)((Map<String,Integer>)config.get("sinks")).get(sink);
    }
}
