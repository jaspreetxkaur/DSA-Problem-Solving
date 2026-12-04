// Title: Find All Numbers Disappeared in an Array
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/

        for(int num : nums) {
            set.add(num);
        }

        List<Integer> ans = new ArrayList<>();

        for(int i = 1; i <= nums.length; i++) {

            if(!set.contains(i)) {
                ans.add(i);
            }

        HashSet<Integer> set = new HashSet<>();

    public List<Integer> findDisappearedNumbers(int[] nums) {
