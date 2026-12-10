class Solution {
    public int numDecodings(String s) {
        if(s.charAt(0)=='0'){
            return 0;
        }
        int parse1 = 1,parse2 = 1;
        for(int i = 1;i<s.length();i++){
            int curr = 0;
            if(s.charAt(i)!='0'){
                curr += parse1;
            }
            int twoDigit = Integer.parseInt(s.substring(i-1,i+1));
            if(twoDigit>=10 && twoDigit<=26){
                curr+=parse2;
            }
            parse2= parse1;
            parse1 =curr;
        }
        return parse1;
    }
}
