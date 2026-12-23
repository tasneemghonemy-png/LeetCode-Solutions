class Solution {
    public String longestCommonPrefix(String[] strs) {
        int minLength= strs[0].length();
        String minLengthString=strs[0];
        String res =  "";
            int count = 0 ;
        for(int i= 1; i < strs.length;i++ ){
            if(strs[i].length() < minLength){
                minLength=strs[i].length();
                minLengthString = strs[i];
            }
        }
        boolean flag = true;
        for(int i = 0; i < minLength && flag; i++){
            char c = minLengthString.charAt(i);
            count = 0;
            for (int j = 0; j < strs.length; j++) {
                if(strs[j].charAt(i) != c){
                    flag = false;
                    break;
                }
                else count++;
            }
            if(count ==  strs.length){
                res = res+ c;
            }
        }
        return res;
    }
}