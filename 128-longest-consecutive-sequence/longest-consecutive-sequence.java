class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int longest=0;
        for(int num:set){
            if(!set.contains(num-1)){
                int curr=num;
                int count=1;
                while(set.contains(curr+1)){
                    curr++;
                    count++;
                }
                longest=Math.max(longest,count);
            }

        }
        return longest;

        // for only increasing order array 
        // if(nums.length==0) return 0;
        // int maxcount=1;
        // int currcount=1;
        // for(int i=1;i<nums.length;i++){
        //     if(nums[i-1]<nums[i]){
        //         currcount++;
        //         maxcount=Math.max(currcount,maxcount);
        //     }else currcount=1;
        // }
        // return maxcount;
    }
}