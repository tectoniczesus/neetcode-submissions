class Solution {
    public int longestConsecutive(int[] nums) {
          Set<Integer> set = new HashSet<>();
          for(int i : nums){
            set.add(i);
          }
          int longest = 0;
          for(int n : set){
            if(!set.contains(n-1)){
                int count = 1;
                int current = n;
                while(set.contains(current + 1)){
                    count++;
                    current++;
                }
                longest = Math.max(longest, count);
            }
          }
          return longest;
    }
    }

