class Solution {
   public  boolean isPalindrome(String s){
         if(s==null){
            return false;
         }
         String withOutDigit = "";
         for (char w : s.toCharArray()) {
             if (Character.isLetterOrDigit(w)) {
                withOutDigit += w;
             }
         }
         
         String lowerCase = withOutDigit.toLowerCase();
         
         String reverse = new StringBuilder(lowerCase).reverse().toString();
         
         
         return lowerCase.equals(reverse);
    }
}
