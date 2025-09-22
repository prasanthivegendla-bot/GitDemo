package Prasanthi;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class StringsWordsCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="I Am Learning Learning Java Java Programming";
		String[] sarr=str.split("\\s+");
		int count=1;
		/*for (String s:sarr) {
			System.out.println(s);
		}*/
		Map<String,Integer> map=new LinkedHashMap<>();
		for(String word:sarr) {
		if(map.containsKey(word)) {
				map.put(word, map.get(word)+1);
		}
		else {
			map.put(word, count);
	}
	}
	//Count number of unique words	
	for(String s:map.keySet()) {
		//if(map.get(s)>1) {
		System.out.println(s+":" + map.get(s));
		//}
	}
	//Print the string by removing duplicates
	for(String s:map.keySet()) {
		//if(map.get(s)>1) {
		System.out.print(s+" ");
		//}
	}
		
		/*Set<String> uniqueWords = map.keySet();

        System.out.println("Duplicate words and their counts:");

        // Iterate through the unique words to find duplicates
        for (String word : uniqueWords) {
            if (map.get(word) > 1) {
                System.out.println(word + ": " + map.get(word));
            }
        }*/
	}

}
