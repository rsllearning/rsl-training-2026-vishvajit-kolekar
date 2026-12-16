# OpenTelemetry Assignment

## Theory: Best-practices review

The sample updateProfile implementation has these issues:

1. It adds the user's password to a span attribute, exposing a secret in telemetry.
2. It never ends the span, so it may remain open and consume resources.
3. It does not make the span current, so database work and logs may not correlate with it.
4. It does not record exceptions or mark the span as failed if the database operation throws.

Use a non-sensitive span name and attributes, make the span current for the operation, record failures, and always end the span in a finally block.

## Knowledge check: MCQs

**Answer key:** 1. A, 2. B, 3. C, 4. C, 5. B, 6. B, 7. B, 8. A, 9. B, 10. C.

**Reasons:**

1. Logs, metrics, and traces are OpenTelemetry's primary signals.
2. OpenTelemetry combined the OpenTracing and OpenCensus projects.
3. The API defines interfaces; the SDK implements them and manages processing and export.
4. Automatic instrumentation collects telemetry without source-code changes.
5. Semantic conventions standardize telemetry names and attributes.
6. traceparent propagates trace context using W3C Trace Context.
7. The Collector provides a vendor-neutral pipeline to process and export telemetry.
8. Head sampling decides at trace start; tail sampling decides after observing the trace.
9. Baggage is user-defined key-value data propagated across services.
10. OTLP is OpenTelemetry's native export protocol.
