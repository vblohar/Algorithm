package brute_force_algorithm;

public class HighestNumber { // finding highest number in array

	public static void main(String[] args) {

		int[] nums = {25,36,14,87,69,45};
		
		int max = 0;
		
		for (int i = 0; i < nums.length; i++) {
			if(nums[i] > max) {
				max = nums[i];
			}
		};
		
		System.out.println(max);

	}

}
