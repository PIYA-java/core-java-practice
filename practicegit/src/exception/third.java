package exception;

public class third {

	public static void main(String[] args) {
		String light_color="Red";
		try
		{
			if(light_color.equals("Red"))
			{
				throw new RedSignalException();
			}
			else if(light_color.equals("Yellow"))
			{
				throw new YellowSignalException();
			}
			else if(light_color.equals("Green"))
			{
				throw new GreenSignalException();
			}
			else {
				System.out.println("signal is not working ...");
			}
		}
		catch(YellowSignalException |  RedSignalException | GreenSignalException ex)
		{
			ex.printStackTrace();
		}
		//catch(RedSignalException ex)
		//{
			//ex.printStackTrace();
			//System.out.println("Oh no");
		//}
		//catch(GreenSignalException ex)
		//{
		//	ex.printStackTrace();
			//	}
		//System.out.println("Hello !");

}
}
		class RedSignalException extends Exception
		{
			public RedSignalException()
			{
				super("Red ");
			}
		}
//class RedSignalException extends Exception
//{
	//public RedSignalException(String str)
	//{
	//	super(str);
//	}
//}
		class YellowSignalException extends Exception
		{
			public YellowSignalException()
			{
				super("Yellow ");
			}
		}
		class GreenSignalException extends Exception
		{
			public GreenSignalException()
			{
				super("Green  ");
			}
		}