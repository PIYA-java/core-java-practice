package classpractice1;

import java.util.HashMap;

public class cl4 {

	public static void main(String[] args) {
		String s = "hello pune, welcome to mumbai";

        String[] chars = s.split("");

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < chars.length; i++) {

            if (map.containsKey(chars[i])) {
                map.put(chars[i], map.get(chars[i]) + 1);
            } else {
                map.put(chars[i], 1);
            }
        }

        int comma = 0;
        int space = 0;
        int vowel = 0;

        for (int i = 0; i < chars.length; i++) {

            if (chars[i].equals(",")) {
                comma++;
            }

            if (chars[i].equals(" ")) {
                space++;
            }
            if (chars[i].equalsIgnoreCase("a") ||
                    chars[i].equalsIgnoreCase("e") ||
                    chars[i].equalsIgnoreCase("i") ||
                    chars[i].equalsIgnoreCase("o") ||
                    chars[i].equalsIgnoreCase("u")) {
                    vowel++;
                }
            }

            System.out.println("Comma frequency: " + comma);
            System.out.println("Space frequency: " + space);
            System.out.println("Vowel frequency: " + vowel);
        }
    }

	
