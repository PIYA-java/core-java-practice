package classpractice;
import java.util.*;
import java.util.List;

public class p6 {

	public static void main(String[] args) {
		List<Integer> list=List.of(10,11,22,33,44,55,66);
		list.stream().filter((i)->{return i%2==0;}).forEach((i)->{System.out.println(i*2);});

	}

}
