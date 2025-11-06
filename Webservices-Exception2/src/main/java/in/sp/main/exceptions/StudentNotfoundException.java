package in.sp.main.exceptions;

//user defined exception
public class StudentNotfoundException extends RuntimeException
{
	public StudentNotfoundException()
	{
		super();
	}

	public StudentNotfoundException(String message)
	{
		super(message);
	}
}
