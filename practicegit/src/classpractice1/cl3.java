package classpractice1;

import java.util.List;

public class cl3 {

	public static void main(String[] args) {
		
		
		String s="PPP";
       List.of("   abc","pqr   ","  stuv  "," xyz")
       .stream()
       .map(String::toUpperCase)
       .map(String::trim)
       .map(s::concat)
       .forEach(System.out::println);
	}

}
class emp
{
	String name;

	public emp(String name) {
		super();
		this.name = name;
	}

	@Override
	public String toString() {
		return "emp [name=" + name + "]";
	}
	
}
