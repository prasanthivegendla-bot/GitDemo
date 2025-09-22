package Prasanthi;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Stringduplicatecharactercount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="I am Learning Java programming";
		String str=s.replaceAll("\\s+", "");
		System.out.print(str);
		 char[] ch=str.toLowerCase().toCharArray();
		System.out.print(str.toCharArray());
		Map<Character,Integer> map=new LinkedHashMap<>();
		int count=1;
		for(char c:ch) {			
			map.put(c, map.getOrDefault(c, 0) + 1); 
		}
		System.out.println("Character Occurrences:");
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println("Test");
        System.out.println("Develop");
	}

}
