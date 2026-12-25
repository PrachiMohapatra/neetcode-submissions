class Solution {

    public String encode(List<String> strs) {
        String str1="";
        for(int i=0;i<strs.size();i++){
            str1+=strs.get(i).length();
            str1+='#';
            str1+=strs.get(i);
        }
        return str1;
    }

    public List<String> decode(String str) {
        ArrayList<String> result = new ArrayList<>();
        int num=0;
        int digit=0;
        int i=0;
        while(i<str.length()){
            while(str.charAt(i) != '#'){
                if(Character.isDigit(str.charAt(i))){
                    digit = Character.getNumericValue(str.charAt(i));
                    num=num*10+digit;
                }
                i++;
            }
            if(str.charAt(i) == '#'){
                i++;
            }
            result.add(str.substring(i,num+i));
            i+=num;
            num=0;
        }
        return result;
    }
}
