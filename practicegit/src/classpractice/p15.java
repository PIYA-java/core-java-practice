package classpractice;

import java.util.List;

public class p15 {

	public static void main(String[] args) {
		List<Integer> list=List.of(10,10,30,40,40);
		list.stream()
		.map((n)->{return n*2;})
        .peek((n)->{System.out.println("after map"+n);})
        .forEach((i)->{System.out.println(i);});

	}

}
