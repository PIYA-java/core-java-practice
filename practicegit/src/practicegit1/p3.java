package practicegit1;

import java.util.function.Predicate;

public class p3 {

	public static void main(String[] args) {
		  Predicate<String> p = (s) -> s.startsWith("A");

	        System.out.println(p.test("Anita"));
	       // System.out.println(p.negate().test("Anil"));

	}

}
