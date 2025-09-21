package brute_force_algorithm;

public class findTargetNumber {

	public static void main(String[] args) {
		
		int[] nums = {25,36,48,29,5}; 
	
		int target = 49;
		boolean found = false;
		
		for (int i = 0; i < nums.length; i++) {
			if(nums[i] == target) {
				found = true;
				break;
			
			}
		}
		
		System.out.println(found);
		
		
	}

}
