package codeforge.Exception;


import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import codeforge.Dto.Response.ApiErrorResponse;


@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {

		Map<String, String> errors = new HashMap<>();

		ex.getBindingResult().getFieldErrors().forEach(error ->
				errors.put(error.getField(), error.getDefaultMessage())
		);

		return ResponseEntity.badRequest().body(errors);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleResourceNotFound(ResourceNotFoundException ex, WebRequest request) {

		ApiErrorResponse error = new ApiErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				ex.getMessage(),
				request.getDescription(false).replace("uri=", ""));

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	@ExceptionHandler(ExecutionTimeoutException.class)
	public ResponseEntity<ApiErrorResponse> handleExecutionTimeout(ExecutionTimeoutException ex, WebRequest request) {

		ApiErrorResponse error = new ApiErrorResponse(
				HttpStatus.REQUEST_TIMEOUT.value(),
				ex.getMessage(),
				request.getDescription(false).replace("uri=", ""));

		return ResponseEntity.status(HttpStatus.REQUEST_TIMEOUT).body(error);
	}

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiErrorResponse> handleRuntimeException(RuntimeException ex, WebRequest request) {

		ApiErrorResponse error = new ApiErrorResponse(
				HttpStatus.BAD_REQUEST.value(),
				ex.getMessage(),
				request.getDescription(false).replace("uri=", ""));

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiErrorResponse> handleGenericException(Exception ex, WebRequest request) {

		ApiErrorResponse error = new ApiErrorResponse(
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Something went wrong: " + ex.getMessage(),
				request.getDescription(false).replace("uri=", ""));

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
	@ExceptionHandler(org.springframework.web.servlet.resource.NoResourceFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleNoResourceFound(
			org.springframework.web.servlet.resource.NoResourceFoundException ex, WebRequest request) {

		ApiErrorResponse error = new ApiErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				"The requested endpoint does not exist",
				request.getDescription(false).replace("uri=", ""));

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
}
