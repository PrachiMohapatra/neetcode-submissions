class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int max=0;
        int element2=0;
        int [] arr=new int[k];
        for(int j=0;j<k;j++){
            for(Map.Entry<Integer,Integer>entry:map.entrySet()){
                int element=entry.getKey();
                int frequency=entry.getValue();
                if(frequency>max){
                    max=frequency;
                    element2=element;
                }
            }
            arr[j]=element2;
            map.remove(element2);
            max=0;
        }
        return arr;
    }
}
