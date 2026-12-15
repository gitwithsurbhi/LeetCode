class BrowserHistory {
    class Node{
     String data;
     Node next;
     Node prev;
       public Node(String data){
        this.data=data;
       }
    }
    public static Node head;
    public static Node curr;
    public BrowserHistory(String homepage) {
        head=new Node(homepage);
        curr=head;
    }
    
    public void visit(String url) {
        curr.next=new Node(url);
        curr.next.prev=curr;
        curr=curr.next;
    }
    
    public String back(int steps) {

     while(steps>0){
      if(curr.prev!=null){
        curr=curr.prev;
      }
      else break;  
        
     steps--;
     }  
     return curr.data; 
    }
    
    public String forward(int steps) {

       while(steps>0){
        if(curr.next!=null){
          curr=curr.next;
        }
        else{
            break;
        }
        steps--;
       } 
       return curr.data;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */