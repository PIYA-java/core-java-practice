package classpractice;

import java.util.List;

public class p13 {

	public static void main(String[] args) {
	//	List<Integer> list=List.of(10,120,30,420,40);
	//	list.stream()
       // .sorted()
        //.forEach((i)->{System.out.println(i);});
		
		List<Integer> list=List.of(10,10,30,40,40);
		list.stream()
        .sorted((n,m)->{return Integer.compare(m,n);})
        .forEach((i)->{System.out.println(i);});

	}

}
