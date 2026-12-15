package classpractice;

import java.util.List;
import java.util.function.Consumer;

public class p5 {

	public static void main(String[] args) {
List<List<List<Integer>>> list=List.of(List.of(List.of(10,20),List.of(30,40)),List.of(List.of(50,60),List.of(70,80)));

		
		three_D1 three=new three_D1();
		three.accept(list);

	}

}
class Even4 implements Consumer<List<List<Integer>>>
{
	public void accept(List<List<Integer>> list)
	{
		for(int i=0;i<list.size();i++)
		{
			for(int j=0;j<list.get(i).size();j++)
			{
			if(list.get(i).get(j) % 2 == 0)
			{
				System.out.println(list.get(i));
			}
		}
	}
}
}
class three_D1 implements Consumer<List<List<List<Integer>>>>
{
	public void accept(List<List<List<Integer>>> t)
	{
		Even4 even=new Even4();
		
		for(int i=0;i<t.size();i++)
		{
			//System.out.println("***********");
			even.accept(t.get(i));
			System.out.println("***********");
		}

	}
}
