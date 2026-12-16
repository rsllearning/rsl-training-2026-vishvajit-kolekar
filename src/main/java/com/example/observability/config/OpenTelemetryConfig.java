package com.example.observability.config;

// import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.opentelemetry.api.GlobalOpenTelemetry;
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.instrumentation.logback.appender.v1_0.OpenTelemetryAppender;
// import io.opentelemetry.sdk.OpenTelemetrySdk;
// import io.opentelemetry.sdk.logs.SdkLoggerProvider;
// import io.opentelemetry.sdk.logs.export.BatchLogRecordProcessor;
// import io.opentelemetry.sdk.metrics.SdkMeterProvider;
// import io.opentelemetry.sdk.metrics.export.PeriodicMetricReader;
// import io.opentelemetry.sdk.resources.Resource;
// import io.opentelemetry.sdk.trace.SdkTracerProvider;
// import io.opentelemetry.sdk.trace.export.BatchSpanProcessor;

// @Configuration
// public class OpenTelemetryConfig {

//        // @Value("${otel.exporter.otlp.endpoint}")
//         private final String endpoint;
//         @Value("${otel.exporter.otlp.headers}")
//         private String auth;
//         @Value("${spring.application.name:otel-application-assignment}")
//         private String serviceName;

//         public OpenTelemetryConfig(@Value("${otel.exporter.otlp.endpoint}") String endpoint) {
//                 this.endpoint = endpoint;
//         }

//         @Bean
//         public OpenTelemetry initialize() {

//                 // if(endpoint == null || endpoint.isBlank()) {
//                 //         endpoint = "https://otlp-gateway-prod-ap-south-1.grafana.net/otlp";
//                 // }

//                 String headerName = "Authorization";
//                 String headerValue = null;

//                 if (auth != null && !auth.isBlank()) {
//                         String prefix = "Authorization=";

//                         if (auth.startsWith(prefix)) {
//                                 headerValue = auth.substring(prefix.length());
//                          }
//                 }


//                 var spanExporterBuilder =
//                         OtlpHttpSpanExporter.builder()
//                                 .setEndpoint(endpoint + "/v1/traces")
//                                 .addHeader(headerName, headerValue)
//                                 .build();

//                 var metricExporterBuilder =
//                         OtlpHttpMetricExporter.builder()
//                         .setEndpoint(endpoint + "/v1/metrics")
//                         .addHeader(headerName, headerValue)
//                         .build();

//                 var logExporterBuilder =
//                         OtlpHttpLogRecordExporter.builder()
//                         .setEndpoint(endpoint + "/v1/logs")
//                         .addHeader(headerName, headerValue)
//                         .build();


//                 Resource resource =
//                         Resource.getDefault().merge(
//                                 Resource.create(
//                                                  Attributes.of(
//                                                                 AttributeKey.stringKey("service.name"),serviceName
//                                                         )
//                                                 )
//                                         );

//                 SdkTracerProvider tracerProvider =
//                         SdkTracerProvider.builder()
//                                 .setResource(resource)
//                                 .addSpanProcessor(
//                                         BatchSpanProcessor.builder(spanExporterBuilder).build())
//                                 .build();

//                 SdkMeterProvider meterProvider =
//                         SdkMeterProvider.builder()
//                                 .setResource(resource)
//                                 .registerMetricReader(
//                                         PeriodicMetricReader.builder(metricExporterBuilder).build())
//                                 .build();

 
//                 SdkLoggerProvider loggerProvider =
//                         SdkLoggerProvider.builder()
//                                 .setResource(resource)
//                                 .addLogRecordProcessor(
//                                         BatchLogRecordProcessor.builder(logExporterBuilder).build())
//                                 .build();

//                 OpenTelemetrySdk sdk =
//                         OpenTelemetrySdk.builder()
//                                 .setTracerProvider(tracerProvider)
//                                 .setMeterProvider(meterProvider)
//                                 .setLoggerProvider(loggerProvider)
//                                 .build();
//                 GlobalOpenTelemetry.set(sdk);
//                 OpenTelemetryAppender.install(sdk);

//                 System.out.println(
//                         "[OpenTelemetryConfig] Initialized OpenTelemetry " +
//                         "(Traces + Metrics + Logs) -> " +
//                         endpoint +
//                         " (service.name=" + serviceName + ")"
//                 );

//                 return sdk;
//     }

// }


@Configuration
public class OpenTelemetryConfig {
    @Bean
    public OpenTelemetry openTelemetry() {
        OpenTelemetry openTelemetry = GlobalOpenTelemetry.get();
        OpenTelemetryAppender.install(openTelemetry);
        return openTelemetry;
    }
}
