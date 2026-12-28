class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int count=1;
        int max=0;
        for(int num:set){
            int var=num;
            if(!set.contains(var-1)){
                if(set.contains(var+1)){
                    count++;
                    var++;
                    while(set.contains(var+1)){
                        count++;
                        var++;
                    }
                }
            }
            max=Math.max(count,max);
            count=1;
        }
        return max;
    }
}
