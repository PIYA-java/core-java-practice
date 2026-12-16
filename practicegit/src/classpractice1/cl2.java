package classpractice1;

import java.util.HashMap;

public class cl2 {

	public static void main(String[] args) {
		
		 String s = "abc,ABC,abc,ABC";

	        String[] chars = s.split("");

	        HashMap<String, Integer> map = new HashMap<>();

	        for (int i = 0; i < chars.length; i++) {

	            if (map.containsKey(chars[i])) {
	                map.put(chars[i], map.get(chars[i]) + 1);
	            } else {
	                map.put(chars[i], 1);
	            }
	        }

	        System.out.println(map);
	}

}
