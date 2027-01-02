class MyHashSet {
    public int n;
    public int N;
    public LinkedList<Integer> []bucket;

    public MyHashSet() {
        n=0;
        N=4;
        bucket=new LinkedList[N];
        for(int i=0;i<N;i++){
            bucket[i]=new LinkedList<>();
         }
    }

    private int hashFunction(int key){
        return Math.floorMod(key,N);
    }
    
    private boolean searchinLL(int key ,int bi){
        for(int i:bucket[bi]){
            if(i==key)return true;
        }
        
        return false;
    }

    private void rehash(){
        LinkedList<Integer> [] oldBucket=bucket;
        N=2*N;
        bucket=new LinkedList[N];
        for(int i=0;i<N;i++){
            bucket[i]=new LinkedList<>();
        }
        n=0;
        for(int i=0;i<oldBucket.length;i++){
            LinkedList<Integer>ll=oldBucket[i];
            for(int j=0;j<ll.size();j++){
                add(ll.get(j));
            }
        }
    }
    public void add(int key) {
     int bi=hashFunction(key);   
     
     if(!searchinLL(key,bi)){
        bucket[bi].add(key);
        n++;
     }

     double lamda=n/(double)n;
     if(lamda>2.0){
        rehash();
     }
    }
    
    public void remove(int key) {
       int bi=hashFunction(key);   
     
     Iterator<Integer> it = bucket[bi].iterator();

        while (it.hasNext()) {
            if (it.next() == key) {
                it.remove();
                n--;
                return;
            }
        }
        
    }
    
    public boolean contains(int key) {
     int bi=hashFunction(key);   
     
     if(searchinLL(key,bi)){
       return true;
     }  
     return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */