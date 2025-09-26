package brute_force_algorithm;

public class FactorialOfNumber {
	
	public static int factorial(int num) {
		
		if(num == 0 || num == 1) return 1;
		
//		return  num * (factorial(num-1));
		
		int factorialNum = 1;
		
		for (int i = 2; i <= num; i++) {
			
			factorialNum = factorialNum * i;
		}
		
		return factorialNum;
		
	}

	public static void main(String[] args) {
		int num = 1;
		
		System.out.println(factorial(num));

	}

}
