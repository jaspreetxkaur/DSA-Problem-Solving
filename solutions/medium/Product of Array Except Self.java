// Title: Product of Array Except Self
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/product-of-array-except-self/

class Solution {
    public int[] productExceptSelf(int[] nums) {
        // prefix product nikalo 
        // suffix product nikalo 
        // dono ko multiply krdo 
        int n = nums.length;
         int prefix=1;
        int[] ans= new int[n];
         for(int i=0;i<n;i++){
            ans[i]= prefix;
         }
            prefix = prefix*nums[i];

