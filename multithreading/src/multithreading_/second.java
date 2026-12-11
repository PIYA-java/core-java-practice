package multithreading_;

public class second {

	public static void main(String[] args) {
		Thread t1=new Thread(()->{
			//while(true)
				for(int j=1;j<=10;j++)
			{
				System.out.println("*");
			}
		},"Priya");
		
		Thread t2=new Thread(()->{
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			for(int i=1;i<=10;i++)
			{
				System.out.println(i);
			}
		},"Riya");
		
		System.out.println(t1.getPriority());
		System.out.println(t2.getPriority());
		
		System.out.println(t1.getName());
		System.out.println(t2.getName());
		t1.start();
		t2.start();

	}

}
