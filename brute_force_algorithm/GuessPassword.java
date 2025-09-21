package brute_force_algorithm;

public class GuessPassword {
	
	public static void main(String[] args) {
		String[] guesses = {"ab", "arg", "abc", "grtde"};
		
		String target = "ab";
		
		for(String guess: guesses) {
			if(target.equals(guess)) {
				System.out.println("Password found: " + guess);
				break;
			}
		}
	}

}
