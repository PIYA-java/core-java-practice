package classpractice;

import java.util.List;

public class p12 {

	public static void main(String[] args) {
	//	List<Integer> list=List.of(10,10,30,40,40);
	//	list.stream()
     //   .distinct()
      //  .forEach((i)->{System.out.println(i);});
		
		List<String> list=List.of("Amit","Raj","Amit");
		list.stream()
        .distinct()
        .forEach((i)->{System.out.println(i);});

	}

}
