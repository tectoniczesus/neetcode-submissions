class Node{
    Node links[] = new Node[26];
    boolean flag = false;
   public Node(){

   }
   boolean containsKey(char ch){
    return (links[ch-'a']!=null);
   }
   void put(char ch, Node node){
    links[ch-'a'] = node;
   }
   Node get(char ch){
     return links[ch-'a'];
   }
   void setEnd(){
    flag = true;
   }
   boolean isEnd(){
    return flag;
   }
}
class WordDictionary {
   private static Node root;
    public WordDictionary() {
    root = new Node();
    }

    public void addWord(String word) {
     Node node = root;
     for(int i = 0;i<word.length();i++){
        if(!node.containsKey(word.charAt(i))){
            node.put(word.charAt(i),new Node());
        }
        node = node.get(word.charAt(i));
     }
     node.setEnd();
    }

    public boolean search(String word) {
   return searchHelper(word,0,root);
    }

    public boolean searchHelper(String word, int index, Node node){
      if(index == word.length()){
        return node.isEnd();
      }
      if(word.charAt(index)!='.'){
        if(!node.containsKey(word.charAt(index))){
          return false;
        }

        return searchHelper(word,index+1,node.get(word.charAt(index)));
      }
        //for the . 
        for(int i = 0;i<26;i++){
          if(node.links[i]!=null){
            if(searchHelper(word,index+1,node.links[i])){
              return true;
            }
          }
        }
        return false;
    }

}
