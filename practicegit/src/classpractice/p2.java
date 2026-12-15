package classpractice;

import java.util.List;
import java.util.function.Consumer;

public class p2 {

	public static void main(String[] args) {

      twoD two=new twoD();
      two.accept(List.of(List.of(11,22,33,44),List.of(55,66,77,88)));

	}

}
class Even1 implements Consumer<List<Integer>>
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
class twoD implements Consumer<List<List<Integer>>>
{
	public void accept(List<List<Integer>> t)
	{
		Even1 even=new Even1();
		
		for(int i=0;i<t.size();i++)
		{
			System.out.println("***********");
			even.accept(t.get(i));
		}

	}
}
