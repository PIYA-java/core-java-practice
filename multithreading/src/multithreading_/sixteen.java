package multithreading_;

public class sixteen {

	public static void main(String[] args) {
		Theatre the=new Theatre();
		the.bookseat("Piya",2);
		System.out.println("*****************************");
		the.bookseat("Priya", 6);
		System.out.println("*****************************");
		the.bookseat("Riya",4);

	}

}
class Theatre
{
	int seats=10;
	public void bookseat(String str,int num)
	{
		System.out.println("user arrived :"+str+" wants to book :"+num);
		if(seats>num) {
			System.out.println("seats available for booking");
			seats=seats-num;
			System.out.println("user : "+str+" booked seats : "+num);
			System.out.println("remaining seats :"+this.seats);
		}
		else
		{
			System.out.println("No seat available for booking");
		}
	}
}
