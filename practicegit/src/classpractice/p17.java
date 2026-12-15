package classpractice;

import java.util.List;

public class p17 {

	public static void main(String[] args) {
		//List<Integer> list=List.of(10,20,30,40,50);
		//long result=list.stream()
		//.count();
		//System.out.println(result);
		
		
		List<Integer> list=List.of(10,20,30,40,50);
		long result=list.stream()
				.filter((n)->{return n>20;})
		.count();
		System.out.println(result);

		

	}

}
