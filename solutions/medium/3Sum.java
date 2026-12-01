// Title: 3Sum
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/3sum/

                    
                    // 3. Duplicate skip sirf sum == 0 milne ke BAAD karna hai
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    // 'right + 1' ki jagah 'right - 1' check hoga
                    while (right > left && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    
                    
                    left++;
                    right--;
                } else if (sum > 0) {
