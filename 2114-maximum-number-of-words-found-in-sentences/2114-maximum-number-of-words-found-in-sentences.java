class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxlength = Integer.MIN_VALUE;
        for(String s : sentences){
            String[] words = s.split(" ");
            maxlength = Math.max(words.length,maxlength);
        }
        return maxlength;
    }
}