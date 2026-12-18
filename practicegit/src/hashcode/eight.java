package hashcode;

import java.util.HashMap;

public class eight {

	public static void main(String[] args) {
		
		        String s = "hello pune, welcome to mumbai";
		        String[] arr=s.split(" ");
				String demo="";
				 for(int i=0;i<arr.length;i++)
				 {
					 demo=demo+arr[i];
							 
					
				 }
				 System.out.println(demo);
		        char[] chars=demo.toCharArray();
		        HashMap<Character, Integer> map = new HashMap<>();
		       

		        for (int i = 0; i < chars.length; i++) {

		          // char ch = s.charAt(i);

		            if (chars[i] == 'a' || chars[i] == 'e' || chars[i] == 'i' ||
		                chars[i] == 'o' || chars[i] == 'u') {

		                if (map.containsKey(chars[i])) {
		                	int freq=map.get(chars[i])+1;
		                    map.put(chars[i], freq);
		                } else {
		                    map.put(chars[i], 1);
		                }
		            }
		        }

		        System.out.println(map);
		    }
		}
		       		
