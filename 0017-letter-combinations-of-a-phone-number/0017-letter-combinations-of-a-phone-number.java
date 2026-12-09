class Solution {
        List<String> result =  new ArrayList<>();
        private void helper(String digits,int index, StringBuilder current,String[] map){
            if(index == digits.length()){
                result.add(current.toString());
                return;
            }
            String letter = map[digits.charAt(index)-'0'];
            for(char ch : letter.toCharArray()){
                current.append(ch);
                helper(digits,index+1,current,map);
                current.deleteCharAt(current.length()-1);
            }
        }

        public List<String> letterCombinations(String digits) {
            if(digits == null || digits.length() ==0){
                return result;
            }
            String[] map = {
                "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"
                };
            
            helper(digits,0,new StringBuilder(), map);
            return result;
        
    }
}