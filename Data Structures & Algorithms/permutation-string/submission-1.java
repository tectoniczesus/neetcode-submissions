class Solution {
    public static boolean isTrue(Map freq, Map freq2){
        if(!freq.equals(freq2)){
          return false;
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) {
         Map<Character, Integer> freq = new HashMap<>();
         for (char c : s1.toCharArray()) {
             freq.merge(c,1,Integer::sum);

         }
         System.out.println("freq" + freq);
         int windSize = s1.length();
         for (int i = 0; i < s2.length(); i++) {
            Map<Character,Integer> freq2 = new HashMap<>();
            int winIdz = 0;
            int idx = i;
            // what i need is 
            // freq = h = 1, e = 1, l = 2, o = 1
            // s2 = abcohello
            while(winIdz<windSize && idx < s2.length()){
            
                freq2.merge(s2.charAt(idx), 1, Integer::sum);
                winIdz++; idx++;
            }
            System.out.println("freq 2 " + freq2);
          if(isTrue(freq, freq2)){
            return true;
          }
            
         }
         return false;
    }
}
