package io.github.publicjobslab.platform.http.response;

public record ApiErrorResponse(
    ApiResponseStatus status,
    String message
) {
}
