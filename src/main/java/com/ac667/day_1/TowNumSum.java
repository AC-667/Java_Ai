package com.ac667.day_1;

import java.util.HashMap;

public class TowNumSum {
    public int[] twoSum(int[] nums, int target){
        int len = nums.length;
        int []ans = new int[2];
        for(int i=0;i<len-1;i++){
            for(int j=i+1;j<len;j++){
                int num = nums[i] + nums[j];
                if(target == num){
                    ans[0] = i;
                    ans[1] = j;
                }
            }
        }
            return ans;
    }

    public int[] twoSum1(int[] nums, int target){
        HashMap<Integer,Integer> huo = new HashMap<>();
        int []ans = new int[2];
        huo.put(target-nums[0],0);
        int num = 0;
        for(int i=1;i<nums.length;i++){
            if(huo.get(nums[i]) != null){
                ans[0] =  huo.get(nums[i]);
                ans[1] = i;
            }
            num= target - nums[i];
            huo.put(num,i);
        }
        return ans;
    }
}
