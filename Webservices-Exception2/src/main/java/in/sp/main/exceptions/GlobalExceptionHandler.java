package in.sp.main.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice    //handle all exceptions
public class GlobalExceptionHandler 
{
	@ExceptionHandler(StudentNotfoundException .class)
   public ResponseEntity<String> handlestdnotfoundexception(StudentNotfoundException ex) 
   {
	   String errormessage=ex.getMessage();
	     return new ResponseEntity<String>(errormessage,HttpStatus.NOT_FOUND);
   }
}
 