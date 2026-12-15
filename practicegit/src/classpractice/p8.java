package classpractice;

import java.util.List;

public class p8 {

	public static void main(String[] args) {
	List.of(11,23,43,22,18,35)
	.stream()
	.sorted()
	.limit(1)
	//.skip(2)
	.forEach((i)->{System.out.println(i);});
	
	}

}
