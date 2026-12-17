package exception;

public class throws_ {

	public static void main(String[] args) {
		
	
		
			int age=18;
			try
			{
				if(age<18)
				{	
				throw new AException("A");
			}
				else if (age > 18)
				{
					throw new BException("B");
				}
				else if(age==18)
				{
					throw new CException("C");	
					}
				else
				{
					System.out.println("Give visa");
				}
				}
			
			catch(Exception ex)
			{
				ex.getMessage();
			}
		
				System.out.println("Visa Authorized");
	}
}
	
	
	class AException extends Exception
	{
	AException(String str)
	{
		super("Hello");
	}
	}
class BException extends Exception
{
	BException(String str)
	{
		super("Hi");
	}
}
class CException extends Exception
{
	CException(String str)
	{
		super("By");
	}
}