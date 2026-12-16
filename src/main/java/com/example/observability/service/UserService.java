package com.example.observability.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.observability.dto.UserRequest;
import com.example.observability.dto.UserResponse;
import com.example.observability.entity.User;
import com.example.observability.exception.DuplicateEmailException;
import com.example.observability.exception.UserNotFoundException;
import com.example.observability.repository.UserRepository;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.metrics.DoubleHistogram;
import io.opentelemetry.api.metrics.LongCounter;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.context.Scope;

/**
 * Service layer that contains business logic for User operations.
 *
 * NOTE: This class includes TODO comments marking where candidates should add
 * manual observability instrumentation (spans, metrics, logs) as part of the
 * assignment. The skeleton intentionally does not contain any observability
 * libraries or runtime configuration.
 */
@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private static final AttributeKey<String> OPERATION_ATTRIBUTE =
            AttributeKey.stringKey("operation");
    private static final AttributeKey<String> STATUS_ATTRIBUTE =
            AttributeKey.stringKey("status");

    private final UserRepository userRepository;
    private final Tracer tracer;
    private final LongCounter operationCount;
    private final DoubleHistogram operationDuration;

    public UserService(UserRepository userRepository, OpenTelemetry openTelemetry) {
        this.userRepository = userRepository;
        this.tracer = openTelemetry.getTracer("otel-application-assignment");

        Meter meter = openTelemetry.getMeter("otel-application-assignment");
        this.operationCount = meter.counterBuilder("users.operation.count")
                .setDescription("Number of user operations")
                .setUnit("{operation}")
                .build();
        this.operationDuration = meter.histogramBuilder("users.operation.duration")
                .setDescription("Duration of user operations")
                .setUnit("s")
                .build();
    }

    /**
     * Create a new user.
     *
     * This is the primary manual-instrumentation target for the assignment.
     * Candidates should add a manual span around this method when implementing
     * observability.
     *
     * @param request request containing name and email
     * @return created user response
     */
    @Transactional
    public UserResponse createUser(UserRequest request) {
        long startTime = System.nanoTime();
        boolean succeeded = false;
        Span span = tracer.spanBuilder("create-user").startSpan();
        try (Scope scope = span.makeCurrent()) {
            span.setAttribute("operation.name", "create-user");
            logger.info("createUser operation status=started");

            if (userRepository.existsByEmail(request.getEmail())) {
                throw new DuplicateEmailException("Email already exists");
            }

            User user = new User();
            user.setName(request.getName());
            user.setEmail(request.getEmail());

            User saved = userRepository.save(user);
            span.setAttribute("user.id", saved.getId());
            UserResponse response = toResponse(saved);
            span.setStatus(StatusCode.OK);
            succeeded = true;
            logger.info("createUser operation status=success user.id={}", saved.getId());
            return response;
        } catch (RuntimeException exception) {
            logger.error("createUser operation status=error exception.type={}",
                    exception.getClass().getSimpleName());
            span.recordException(exception);
            span.setStatus(StatusCode.ERROR);
            throw exception;
        } finally {
            span.end();
            recordOperation("create", startTime, succeeded);
        }
    }

    /**
     * Retrieve a user by id.
     *
     * This endpoint is a primary target for automatic instrumentation verification —
     * candidates should run the application with their chosen instrumentation tooling
     * to verify that HTTP, controller and JDBC/framework-level spans are generated automatically.
     *
     * @param id user id
     * @return user response
     */
    @Transactional(readOnly = true)
    public UserResponse getUser(Long id) {
        long startTime = System.nanoTime();
        boolean succeeded = false;
        logger.info("getUser operation status=started user.id={}", id);
        try {
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
            UserResponse response = toResponse(user);
            succeeded = true;
            logger.info("getUser operation status=success user.id={}", id);
            return response;
        } catch (RuntimeException exception) {
            logger.error("getUser operation status=error user.id={} exception.type={}",
                    id, exception.getClass().getSimpleName());
            throw exception;
        } finally {
            recordOperation("get", startTime, succeeded);
        }
    }

    /**
     * Delete a user by id.
     *
     * This operation is intended to demonstrate coexistence of automatic and
     * manual instrumentation: framework-level tooling may produce the top-level HTTP span
     * while the candidate can add a business-level span around the delete operation.
     *
     * @param id user id
     */
    @Transactional
    public void deleteUser(Long id) {
        long startTime = System.nanoTime();
        boolean succeeded = false;
        Span span = tracer.spanBuilder("delete-user").startSpan();
        try (Scope scope = span.makeCurrent()) {
            span.setAttribute("operation.name", "delete-user");
            span.setAttribute("user.id", id);
            logger.info("deleteUser operation status=started user.id={}", id);

            User user = userRepository.findById(id)
                    .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
            userRepository.delete(user);
            span.setStatus(StatusCode.OK);
            succeeded = true;
            logger.info("deleteUser operation status=success user.id={}", id);
        } catch (RuntimeException exception) {
            logger.error("deleteUser operation status=error user.id={} exception.type={}",
                    id, exception.getClass().getSimpleName());
            span.recordException(exception);
            span.setStatus(StatusCode.ERROR);
            throw exception;
        } finally {
            span.end();
            recordOperation("delete", startTime, succeeded);
        }
    }

    private void recordOperation(String operation, long startTime, boolean succeeded) {
        Attributes attributes = Attributes.of(
                OPERATION_ATTRIBUTE, operation,
                STATUS_ATTRIBUTE, succeeded ? "success" : "error");
        operationCount.add(1, attributes);
        operationDuration.record((System.nanoTime() - startTime) / 1_000_000_000.0, attributes);
    }

    /**
     * Map entity to response DTO.
     */
    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }
}
