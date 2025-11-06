package in.sp.main.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler
{
	@ExceptionHandler(Exception.class)
	public ResponseEntity<CustomErrorResponse> handleallexception(Exception ex)
	{
		CustomErrorResponse errorresponse=new CustomErrorResponse(LocalDateTime.now(), ex.getMessage());
		  HttpStatus httpsts=HttpStatus.BAD_REQUEST;
		  return ResponseEntity.status(httpsts).body(errorresponse);
	}

	//bcz here we cant return normal string,we store timestamp,message in object and return it.
}
