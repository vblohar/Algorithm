package brute_force_algorithm;

public class HighestSumOfSubstring {
	
	public static void findHighestSum(int[] nums) {
		int highestSum = 0;
		
		for (int i = 0; i < nums.length; i++) {
			int sum = 0;
			for (int j = i; j < nums.length; j++) {
				sum += nums[j];
				if(highestSum < sum) {
					highestSum = sum;
				}
			}
		}
		
		System.out.println("Highest Sum of substring: " + highestSum);
	}
	
	public static void main(String[] args) {
		int[] nums = {-1,3,4,-6,-2,1,4,3,-4 };
		
		findHighestSum(nums);
	}

}
