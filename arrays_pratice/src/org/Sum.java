package org;

import helper_classes.ArrayOperations;

public class Sum {
	public static void main(String[] args) {
		int nums[]=ArrayOperations.readArray();
		int target=9;
		int[] res=twoSums(nums,target);
		System.out.println(res);
	}

	private static int[] twoSums(int[] nums, int target) {

		int[] res=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length ;j++){
                if(nums[i]+nums[j]==target  && i!=j){
                    res[0]=i;res[1]=j;
                    break;
                }
            }
            break;
        }
        return res;
	}
	
}
