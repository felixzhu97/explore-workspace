package com.iam.common.controller;

import com.explore.errors.Problems;
import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

/**
 * Maps domain validation failures to RFC 9457 problem details.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

  /**
   * Handles illegal arguments as HTTP 400 responses.
   *
   * @param ex the validation failure
   * @param request the failing request (used for RFC 9457 {@code instance})
   * @return problem detail with type {@code /problems/invalid-request}
   */
  @ExceptionHandler(IllegalArgumentException.class)
  public ProblemDetail handleIllegalArgument(IllegalArgumentException ex, WebRequest request) {
    ProblemDetail problem =
        Problems.of(HttpStatus.BAD_REQUEST, "INVALID_REQUEST", ex.getMessage());
    problem.setInstance(URI.create(request.getDescription(false).replace("uri=", "")));
    return problem;
  }
}
