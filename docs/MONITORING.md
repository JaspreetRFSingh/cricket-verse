# Monitoring & Observability

## Metrics Collection
Each service exposes metrics via Spring Boot Actuator at `/actuator/metrics`.

### Key Metrics
- `http.server.requests` — HTTP request count and latency
- `jvm.memory.used` — JVM memory usage
- `process.cpu.usage` — CPU utilization
- `hikaricp.connections.active` — Active DB connections

## Health Endpoints
- Individual service: `http://localhost:{port}/actuator/health`
- Aggregated: `http://localhost:8080/api/v1/health`

## Planned: Spring Cloud Sleuth + Zipkin for distributed tracing
