class MyHashMap {
    
    public static class Node{
        int  key;
        int value;
        public Node(int key,int value){
           this.key=key;
           this.value=value;
        }
    }
    public  int n;
    public  int N;
    public  LinkedList<Node> []bucket;
    public MyHashMap() {
        N=4;
        bucket=new LinkedList[N];
        for(int i=0;i<N;i++){
            bucket[i]=new LinkedList<>();
        }
    }
    private int hashFunction(int key){
       
        return Math.floorMod(key,N);
    }
    private int searchinLL(int key,int bi){
        LinkedList<Node> ll=bucket[bi];
        for(int i=0;i<ll.size();i++){
            Node node=ll.get(i);
            if(node.key==key){
                return i;

            }
        }
        return -1;
    } 
    private void rehash(){
     LinkedList<Node> []oldBucket=bucket;
     N=2*N;
     bucket=new LinkedList[N];
     for(int i=0;i<N;i++){
        bucket[i]=new LinkedList<>();
     }
     n=0;
     for(int i=0;i<oldBucket.length;i++){
        LinkedList<Node> ll=oldBucket[i];
        for(int j=0;j<ll.size();j++){
            Node node=ll.get(j);
            put(node.key,node.value);
        }
     }
    }
    public void put(int key, int value) {
     int bi=hashFunction(key);   
     int di=searchinLL(key,bi);
     if(di!=-1){
        Node node=bucket[bi].get(di);
        node.value=value;
        
     }else{
        Node newNode=new Node(key,value);
        bucket[bi].add(newNode);
        n++;
     }

     double lamda=n/(double)N;
     if(lamda>2.0){
        rehash();
     }
    }
    
    public int get(int key) {
    int bi=hashFunction(key);   
     int di=searchinLL(key,bi);
     if(di!=-1){
        Node node=bucket[bi].get(di);
       return node.value;
        
     }else{
        return -1;
     }
    
    }
    
    public void remove(int key) {
    int bi=hashFunction(key);   
    int di=searchinLL(key,bi);
    if(di!=-1){
        bucket[bi].remove(di);
       
        n--;
     }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */