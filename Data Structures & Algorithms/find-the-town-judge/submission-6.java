class Solution {
    public int findJudge(int n, int[][] trust) {
        int judge=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        if(trust.length==0){
            if(n==1){
                return 1;
            }
            else{
                return -1;
            }
        }
        for(int i=1;i<=n;i++){
            map.put(i,0);
        }
        for(int i=0;i<trust.length;i++){
            map.put(trust[i][1],map.get(trust[i][1])+1);
        }
        for(int i=1;i<=n;i++){
            if(map.get(i)==n-1){
                int j=0;
                while(j<trust.length){
                    if(trust[j][0]==i){
                        return -1;
                    }
                    j++;
                }
                judge=i;
                return judge;
            }
        }
        return -1;
    }
}