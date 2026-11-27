class Solution {
    public boolean isSameFreq(int []freq,int[] freq1){
         for(int i = 0;i<26;i++){
            if(freq[i]!=freq1[i]){
                return false;
            }
         }
         return true;
     }
    public boolean checkInclusion(String s1, String s2) {
        int freq[] = new int[26]; // a = 1,b = 1, c = 1
        for(int i = 0;i<s1.length();i++){
            freq[s1.charAt(i) - 'a']++;
        }
        int windSize = s1.length();
        for(int i = 0;i<s2.length();i++){
            int windIdx = 0;
            int idx = i;
            int windFreq[] = new int[26];
            while(windIdx < windSize && idx < s2.length()){
                windFreq[s2.charAt(idx) - 'a']++;
                windIdx++; idx++;
            }

            if(isSameFreq(freq,windFreq)){
                return true;
            }
        }
      return false;
    }
}
