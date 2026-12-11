package multithreading_;

public class thirtyone {
	public static void main(String[] args) {
		
		    vola v=new vola();

		        Thread t1 = new Thread(() -> {

		          v.reader();
		        });

		        Thread t2 = new Thread(() -> {
		        	 try {
		                 Thread.sleep(2000);
		             }
		             catch (InterruptedException e) {
		                 e.printStackTrace();
		             }

		          v.writer();
		        });

		        t1.start();
		        t2.start();
		    }
		}
class vola
{
	volatile boolean flag=true;
	public void reader()
	{
		  while (flag) {

          }

          System.out.println("Thread 1 stopped");
	}
	public void writer()
	{
		 
          flag = false;

          System.out.println("Flag changed to false");
	}
}