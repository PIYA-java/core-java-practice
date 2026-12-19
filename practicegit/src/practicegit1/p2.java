package practicegit1;

import java.util.function.Predicate;

public class p2 {

	public static void main(String[] args) {
		Predicate <Integer> pred=(t)->{return t>5 && t%2==0;};
		System.out.println(pred.test(6));

	}
}

		       
	
