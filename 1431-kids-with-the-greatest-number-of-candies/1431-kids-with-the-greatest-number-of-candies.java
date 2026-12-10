class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int ec) {
        int maxcandies = 0;
        for(int a : candies){
            maxcandies = Math.max(maxcandies,a);
        }
        List<Boolean> res = new ArrayList<>();
        for(int b : candies){
            if((b + ec )>= maxcandies){
                res.add(true);
            }else
                res.add(false);
        }
        return res;

    }
}