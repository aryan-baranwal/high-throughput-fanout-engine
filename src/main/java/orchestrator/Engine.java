
package orchestrator;

import config.AppConfig;
import ingestion.FileStreamer;
import sink.*;
import metrics.Metrics;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Engine {

    public void start() throws Exception {

        AppConfig config = new AppConfig("application.yaml");

        List<Sink> sinks = List.of(
                new RestSink(config.getRate("rest")),
                new GrpcSink(config.getRate("grpc")),
                new MqSink(config.getRate("mq")),
                new WideColumnSink(config.getRate("wide"))
        );

        var executor = Executors.newVirtualThreadPerTaskExecutor();

        ScheduledExecutorService metricsScheduler = Executors.newSingleThreadScheduledExecutor();
        metricsScheduler.scheduleAtFixedRate(() -> {
            System.out.println("Processed: " + Metrics.processed.get() +
                    " Success: " + Metrics.success.get() +
                    " Failure: " + Metrics.failure.get());
        }, 5, 5, TimeUnit.SECONDS);

        FileStreamer streamer = new FileStreamer();

        streamer.stream(config.getFilePath(), record -> {
            for (Sink sink : sinks) {
                executor.submit(() -> {
                    try {
                        sink.publish(record);
                        Metrics.processed.incrementAndGet();
                    } catch (Exception e) {
                        Metrics.failure.incrementAndGet();
                    }
                });
            }
        });
    }
}
