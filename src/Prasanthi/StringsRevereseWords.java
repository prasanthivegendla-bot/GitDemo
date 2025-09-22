package Prasanthi;

public class StringsRevereseWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="How are you";
		String[] sarr=str.split("\\s+");
		
		for(String s:sarr) {
			String reverseword="";
			for(int i=s.length()-1;i>=0;i--) {
				reverseword=reverseword+s.charAt(i);
			}
			System.out.print(reverseword + " ");
		}
	}

}
