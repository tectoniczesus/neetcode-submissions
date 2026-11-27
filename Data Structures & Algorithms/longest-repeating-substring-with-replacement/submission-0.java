class Solution {
    public int characterReplacement(String s, int k) {
        int N = s.length(); // length of the string
        int window_start = 0; //starting pointer
        int max_length = 0; 
        int max_count = 0; //  counting the maximum freq of character
        int [] char_count = new int[26];
        for(int window_end = 0;window_end<N;window_end++){
           char_count[s.charAt(window_end) - 'A']++; //. adding the frequncy
           //  of character within the sliding window
           int curr_char_count = char_count[s.charAt(window_end) - 'A'];
           max_count  = Math.max(max_count,curr_char_count);
           while(window_end - window_start - max_count + 1 > k){
            char_count[s.charAt(window_start) - 'A']--; // removing the starting character
            //. from the window if the k is not limited for the range
            window_start++;
           } 
           max_length = Math.max(max_length, window_end - window_start + 1);


        }
      

        return max_length;
    }
}
