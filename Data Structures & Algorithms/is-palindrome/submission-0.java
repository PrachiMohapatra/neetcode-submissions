class Solution {
    public boolean isPalindrome(String s) {
        String t = "";
        for(int i=0;i<s.length();i++){
            if (Character.isLetterOrDigit(s.charAt(i))) {
                t+=Character.toLowerCase(s.charAt(i));
            }
        }
        char []arr =new char [t.length()];
        for(int i=0;i<t.length();i++){
            arr[i]=t.charAt(i);
        }
        int low=0;
        int high=arr.length-1;
        while(low < high){
            if(arr[low]==arr[high]){
                low++;
                high--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}
