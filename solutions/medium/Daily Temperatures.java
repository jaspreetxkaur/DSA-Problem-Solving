// Title: Daily Temperatures
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/daily-temperatures/

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && temperatures[i]> temperatures[st.peek()]){
                int prevIndex = st.pop();
            }
                ans[prevIndex]= i- prevIndex;

            st.push(i);
        int[] ans = new int[n];
