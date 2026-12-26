class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] dp = new boolean[100+1];
        List<Integer> res = new ArrayList<>();

        for(int i=0; i < bulbs.size(); i++){
            int curr = bulbs.get(i);
            if(dp[curr]){
                dp[curr] = false;
            }else{
                dp[curr] = true;
            }

            



        }


        for(int i =0; i < dp.length; i++){
            if(dp[i]){
                res.add(i);
            }
        }


        return res;
        
    }
}