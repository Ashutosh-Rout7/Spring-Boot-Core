package in.sp.main.exceptions;

 
import java.time.LocalDateTime;

public class CustomErrorResponse 
{
	private LocalDateTime timestamp;
	private String error;
	
	//create getter and setter methods or constructor:
	public CustomErrorResponse(LocalDateTime timestamp,String error)
	{
		this.timestamp=timestamp;
		this.error=error;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

}
