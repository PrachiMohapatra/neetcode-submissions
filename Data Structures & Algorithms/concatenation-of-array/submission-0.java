class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int len=2*n;
        int [] ans=new int[len];
        for(int i=0;i<n;i++){
            ans[i]=nums[i];
        }
        int temp=0;
        for(int j=n;j<len;j++){
            ans[j]=nums[temp]; 
            temp++;    
        }
        return ans;
    }
}