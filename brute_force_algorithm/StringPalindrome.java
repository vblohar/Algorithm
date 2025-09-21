package brute_force_algorithm;

public class StringPalindrome {
	
	public static void main(String[] args) {
		String word = "madam";
		
		boolean isPalindrome = true;
		
		for (int i = 0; i < word.length()/2; i++) {
			if(word.charAt(i) != word.charAt(word.length()-1-i)) {
				isPalindrome = false;
			}
		}
		
		System.out.println(isPalindrome);
	}

}
