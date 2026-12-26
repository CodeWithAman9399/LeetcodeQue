class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 1;
        if(nums.length==0){
            return 0;
        }

        HashSet<Integer> set = new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        for(int num : set){
            if(!set.contains(num-1)){
                int x  = num;
                int count = 1;
                while(set.contains(x+1)){
                    x++;
                    count++;
                }
                longest = Math.max(longest,count);
            }
        }
        return longest;
    }
}