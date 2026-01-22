package jsp.springboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import jsp.springboot.dto.ResponseStructure;

@ControllerAdvice
public class GlobelExceptionHandler extends ResponseEntityExceptionHandler{
		
    		// Handle IdNotFoundException
		@ExceptionHandler(IdNotFoundException.class)
		public ResponseEntity<ResponseStructure<String>>handleINFE(IdNotFoundException exception){
			ResponseStructure<String> response = new ResponseStructure<String>();
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Failure");
			response.setData(exception.getMessage());
			
			return new ResponseEntity<ResponseStructure<String>>(response , HttpStatus.NOT_FOUND);
		}
		
		// Handle NoRecordAvailableException ..
	    @ExceptionHandler(NoRecordAvailableException.class)
	    public ResponseEntity<ResponseStructure<String>> handleNoRecord(NoRecordAvailableException exception) {
	        ResponseStructure<String> response = new ResponseStructure<>();
	        response.setStatusCode(HttpStatus.NOT_FOUND.value());
	        response.setMessage("Not Available");
	        response.setData(exception.getMessage());

	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }
}