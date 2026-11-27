class Solution {
    public String minWindow(String s, String t) {
     if(s.length()<t.length()){
        return "";
     }  

     //defining the char arr
     int [] charArr = new int[128];
     //add the target char into arr
     for(char c: t.toCharArray()){
        charArr[c]++;
     }
     //define the requiredCount left right windsize and stating indx
     int i = 0;
     int windSize = Integer.MAX_VALUE;
     int start_index = 0;
     int requiredCount = t.length();
     for(int j = 0;j<s.length();j++){
        char r = s.charAt(j);
        if(charArr[r]>0){
            requiredCount--;
        }
        charArr[r]--;
        while(requiredCount==0){
            if(j-i+1<windSize){
                windSize = j-i+1;
                start_index = i;
            }
            char l = s.charAt(i);
            charArr[l]++;
            if(charArr[l]>0){
                requiredCount++;
            }
            i++;
        }
     }
     return windSize == Integer.MAX_VALUE ? "":s.substring(start_index,start_index+windSize);
    }
}
