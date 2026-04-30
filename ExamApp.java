package exception.example;
class InvalidMarksException extends Exception
{
	public InvalidMarksException(String msg)
	{
		super(msg);
	}
}
class StudentNotFoundException extends Exception
{
	public StudentNotFoundException(String msg)
	{
		super(msg);
	}
}
class EvaluationService
{
	public void getdata(String studentId,String name,int marks)throws InvalidMarksException,StudentNotFoundException
	{
		if(studentId==null || studentId.trim().isEmpty())
		{
			throw new StudentNotFoundException("student id cannot be empty.");
		}
		if(marks<0 || marks >100)
		{
			throw new InvalidMarksException("invalid marks");
		}
		 if(marks>=75)
	           
	       {
	           System.out.println(" Distinction ");
	       }
	       else if(marks>=60 && marks<=74)
	       {
	           System.out.println(" first class ");
	       }
	       else if(marks>=50 && marks<=59)
	       {
	           System.out.println(" second class ");
	       }
	       else {
	           System.out.println(" fail ");
	       }
		 
		 System.out.println("stdid is :"+studentId);
		 System.out.println("stdname is:"+ name);
	     System.out.println("stdmarks is:"+ marks);
	}
}
public class ExamApp 
{
	public static void main(String[] args) throws InvalidMarksException,StudentNotFoundException
	{
		EvaluationService s1 = new EvaluationService();
		try {
		s1.getdata("1","tanuja",80);
		}
		catch(InvalidMarksException e)
		{
			System.out.println(e.getMessage());
		}catch(StudentNotFoundException e)
		{
			System.out.println(e.getMessage());
		}
	}
}
