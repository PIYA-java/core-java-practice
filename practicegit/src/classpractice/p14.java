package classpractice;

import java.util.List;

public class p14 {

	public static void main(String[] args) {
		//List<Integer> list=List.of(10,20,30,40,50);
		//list.stream()
        //.limit(2)
        //.skip(1)
        //.forEach((i)->{System.out.println(i);});
		
		List<String> list=List.of("Amit","Raj","Neha","Priya");
		list.stream()
        .limit(3)
        //.skip(2)
        .forEach((i)->{System.out.println(i);});

	}

}
