class Solution {
    public String optimalDivision(int[] arr) {
       ArrayList<String>li=new ArrayList<>();
       for(int i=0;i<arr.length;i++){
        String s=String.valueOf(arr[i]);
        li.add(s);
       }
       StringBuilder br=new StringBuilder("");
       Queue<String>q=new LinkedList<>();
      if(li.size()==1){
        return li.get(0);
      }
       if(li.size()>2){
        q.add(li.get(0));
      q.add("/");
      q.add("(");
      
      for(int i=1;i<li.size();i++){
        q.add(li.get(i));
        if(i<li.size()-1){
            q.add("/");
        }
      }
      q.add(")");
       }
       else if(li.size()==2){
         q.add(li.get(0));
      q.add("/");
      q.add(li.get(1));
       }
      while (!q.isEmpty()) {
       String ans=q.remove();
       br.append(ans);
      }
       
      return br.toString();
    }
}