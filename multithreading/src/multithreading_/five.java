package multithreading_;

public class five {

	public static void main(String[] args) {
		Thread t1=new Thread(()->
		{
			System.out.println("Thread using lambda");
		});
		t1.run();
		
			}

}
