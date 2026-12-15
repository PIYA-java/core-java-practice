package classpractice;

import java.util.List;
import java.util.function.Consumer;

public class p4 {

	public static void main(String[] args) {
		List<List<List<Integer>>> list=List.of(List.of(List.of(10,20),List.of(30,40)),List.of(List.of(50,60),List.of(70,80)));

		
		threeD three=new threeD();
		three.accept(list);
		
	}

}
class threeD implements Consumer<List<List<List<Integer>>>>
{

	@Override
	public void accept(List<List<List<Integer>>> t) {
		for(int i=0;i<t.size();i++)
		{
			System.out.println(t.get(i));
		}
		
	}
	
}