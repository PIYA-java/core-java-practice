package multithreading_;

import java.nio.file.spi.FileSystemProvider;
import java.util.ArrayList;

public class twenty {

	public static void main(String[] args) {
		Demo d=new Demo();
		d.demomethod();

	}

}
class Demo
{
	ArrayList<Integer> arr=new ArrayList<Integer>();
	public void demomethod()
	{
		while(true)
		{
		if(arr.size()>=5)
		{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Removed Elements :"+arr.remove(0));
		}
	
	else
	{
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Adding Elements:::");
		arr.add(23);
	}
}}
}
