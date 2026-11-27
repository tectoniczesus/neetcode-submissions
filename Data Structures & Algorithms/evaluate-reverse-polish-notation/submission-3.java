class Solution {
     Stack<Integer> stack = new Stack<>();
    public int evalRPN(String[] tokens) {
        for(String i: tokens){
          if(!i.equals("+") && 
          !i.equals("-")&& 
          !i.equals("*") && 
          !i.equals("/")){
            stack.push(Integer.parseInt(i));
          }else{
              int val1 = stack.pop();
              int val2 = stack.pop();
              int result = operations(val2,val1,i.charAt(0));
              stack.push(result);
          }
        }
        return stack.peek();
    }

    public int operations(int val1, int val2, char operations){
      switch(operations){
        case '+':
        return val1 + val2;
        case '-':
        return val1 - val2;
        case '*':
        return val1 * val2;
        case '/':
        return val1 / val2;
      }
      return 0;
    }
}
