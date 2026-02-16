
# High-Throughput Fan-Out Engine (Full Implementation)

## Features
- Streaming file ingestion (no full memory load)
- Virtual Threads (Java 21+)
- Token Bucket rate limiting per sink
- Retry with exponential backoff (max 3)
- Scheduled metrics every 5 seconds
- Config-driven YAML
- Parallel multi-sink fan-out
- Zero data loss accounting (success/failure metrics)

## Build
mvn clean package

## Run
java -jar target/high-throughput-fanout-engine-1.0.0.jar

## Test
mvn test
