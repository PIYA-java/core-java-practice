package classpractice;

import java.util.List;

public class p16 {

	public static void main(String[] args) {
		List<Integer> list=List.of(10,20,30,40);
		list.stream()
		.forEach((i)->{System.out.println(i);});

	}

}
