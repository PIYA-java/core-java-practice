package classpractice;

import java.util.List;
import java.util.function.Consumer;

public class p3 {

	public static void main(String[] args) {
		
		List<Integer> list1=List.of(34,35,23,76,56,12,11,87,88);
		List<Integer> list2=List.of(22,33,44,55,66,77,88,99,11);
		List<Integer> list3=List.of(324,325,223,726,5226,122,1221,827,882);
		List<Integer> list4=List.of(272,373,447,575,676,777,878,979,171);
		
		List<List<Integer>> list5=List.of(list1,list2,list3,list4);
				
		System.out.println(list5);
		System.out.println("***************************************************************************");

		
		two_D t=new two_D();
		
		t.accept(list5);
		
	}

}
class Even2 implements Consumer<List<Integer>>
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
class two_D implements Consumer<List<List<Integer>>>
{
	public void accept(List<List<Integer>> t)
	{
		Even2 even=new Even2();
		
		for(int i=0;i<t.size();i++)
		{
			//System.out.println("***********");
			even.accept(t.get(i));
			System.out.println("***********");
		}

	}
}

