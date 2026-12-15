package classpractice;

import java.util.List;

public class p11 {

	public static void main(String[] args) {
	//	List<Integer> list=List.of(10,20,30,40);
	//	list.stream()
     //   .map((n)->{return n*2;})
      //  .forEach((i)->{System.out.println(i);});
		
		List<String> list=List.of("Amit","Raj");
		list.stream()
        .map((n)->{return n.toUpperCase();})
        .forEach((i)->{System.out.println(i);});
		
	}

}
