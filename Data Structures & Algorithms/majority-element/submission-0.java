class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
                if(map.get(nums[i]) > (n/2)){
                    return nums[i];
                }
            }
            else{
                map.put(nums[i],1);
            }
        }
        int result=0;
        for(int key:map.keySet()){
            if(key>result){
                result=key;
            }
        }
        return result;
    }
}