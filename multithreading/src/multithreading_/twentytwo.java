package multithreading_;

import java.util.ArrayList;

public class twentytwo {

	public static void main(String[] args) {
	School sch=new School();
	sch.addremove();

	}

}
class School
{
	ArrayList<Integer> arr=new ArrayList<Integer>();
	int counter=0;
	public void addremove()
	{
		while(true)
		{
			//System.out.println("Update size :"+arr.size());
			if(arr.size()<3)
			{
				System.out.println("Additing Elements");
				try {
					Thread.sleep(3000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				arr.add(++counter);
				System.out.println("Added the elements "+counter);
				//arr.add(23);
			}
			else
			{
				
				System.out.println("Remove Elements size is greater than 3 ");
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				arr.remove(0);
			}
		}
	}
}