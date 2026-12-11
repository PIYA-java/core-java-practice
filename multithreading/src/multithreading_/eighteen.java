package multithreading_;

public class eighteen {

	public static void main(String[] args) {
		BusTicket bt=new BusTicket();
		Thread t=new Thread(()->{
			System.out.println("Booking 1");
			bt.bookseat("Piya",30);

		});
				Thread t1=new Thread(()->{
					System.out.println("Booking 2");
					bt.bookseat("Priya", 20);
				});
		Thread t2=new Thread(()->{
			System.out.println("Booking 3");
			bt.bookseat("Riya",70);
		});
//		Thread t3=new Thread(()->{
//			System.out.println("Booking 4");
//			bt.bookseat("Pooja",10);
//		});
//		Thread t4=new Thread(()->{
//			System.out.println("Booking 5");
//			bt.bookseat("Priti",8);
//		});
		
t.start();
t1.start();
t2.start();
//t3.start();
//t4.start();
	}

}
class BusTicket
{
	int seats=100;
	public void bookseat(String str,int num)
	{
		
		System.out.println("Wel-Come :"+str);
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("******************************************");
		System.out.println("user arrived :"+str+" wants to book ticket :"+num);
		synchronized(this) {
		if(seats>num) {
			
			System.out.println("seats available for booking "+seats);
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


}

