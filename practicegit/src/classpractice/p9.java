package classpractice;

import java.util.List;

public class p9 {

	public static void main(String[] args) {
		boolean result=List.of(11,22,33,44,55,66,77)
		.stream()
		//.anyMatch((i)->{return i>20;});
		
		//.allMatch((i)->{return i>20;});
		
		.noneMatch((i)->{return i>20;});
		System.out.println(result);

	}

}
