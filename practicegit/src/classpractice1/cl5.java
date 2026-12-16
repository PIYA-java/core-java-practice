package classpractice1;

import java.util.Optional;

public class cl5 {

	public static void main(String[] args) {
		Optional<Integer> op = Optional.ofNullable(25);

               System.out.println("get(): " + op.get());

        
        System.out.println("isPresent(): " + op.isPresent());

               System.out.print("ifPresent(): ");
        op.ifPresent(i -> System.out.println(i));

       
        System.out.println("filter(): " +
                op.filter(i -> i > 20));

                System.out.println("map(): " +
                op.map(i -> i * 2));

        
        System.out.println("orElse(): " +
                op.orElse(0));

               System.out.println("orElseGet(): " +
                op.orElseGet(() -> 100));

       
            }
}

	
