package multithreading_;

public class seventeen {

	public static void main(String[] args) {
		Theatre1 the=new Theatre1();
		Thread t=new Thread(()->{
			
			the.bookseat("Piya",2);

		});
				Thread t1=new Thread(()->{
					the.bookseat("Priya", 6);
				});
		Thread t2=new Thread(()->{
			the.bookseat("Riya",4);
		});
		
t.start();
t1.start();
t2.start();
	}

}
class Theatre1
{
	int seats=10;
	public synchronized void bookseat(String str,int num)
	{
		System.out.println("user arrived :"+str+" wants to book :"+num);
		if(seats>num) {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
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
