// Title: Two Sum
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/two-sum/

class Solution {
    public int[] twoSum(int[] nums, int target) {
        // needed = target - nums[i];
        // agar hashmap me hai vo. to return map.get(needed) nums[i];
        // agar nhi hai element. to add krdege hashmap me 
        // agar kuch n mila to return {-1,-1};
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i=0;i<n;i++){
            int needed = target - nums[i];
            if(map.containsKey(needed)){
                return new int[] {map.get(needed), i};
            }
