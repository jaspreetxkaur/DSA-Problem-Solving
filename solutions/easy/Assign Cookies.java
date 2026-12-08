// Title: Assign Cookies
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/assign-cookies/

class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i =0; // for child array
        int j =0;  // for cookie array 
        int count =0;
        while(i< g.length && j<s.length){
            if(s[j]>= g[i]){
                count ++;
            }
                i++;
                j++;
            else{
