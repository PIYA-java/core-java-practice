package classpractice;

import java.util.List;
import java.util.function.Consumer;

public class p1 {

	public static void main(String[] args) {
		
		List<Integer> list1=List.of(34,35,23,76,56,12,11,87,88);
		List<Integer> list2=List.of(22,33,44,55,66,77,88,99,11);
		
		Even even=new Even();
		
		System.out.println("**************");
		even.accept(list1);
		System.out.println("**************");
		 even.accept(list2);

	}

}
class Even implements Consumer<List<Integer>>
{
	public void accept(List<Integer> t)
	{
		for(int i=0;i<t.size();i++)
		{
			if(t.get(i)%2==0)
			{
				System.out.println(t.get(i));
			}
		}
	}
}
