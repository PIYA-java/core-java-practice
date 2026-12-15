package classpractice;

import java.util.List;

public class p10 {

	public static void main(String[] args) {
	//	List<Integer> list=List.of(10,20,30,40);
	//	list.stream()
	//	.filter((n)->{return n>20;})
	//	.forEach((i)->{System.out.println(i);});
		
		List<String> list=List.of("Amit","Raj","Anu");
		list.stream()
		.filter((n)->{return n.startsWith("A");})
		.forEach((i)->{System.out.println(i);});

	}

}
