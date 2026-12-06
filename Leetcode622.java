class MyCircularQueue {
    int[] q;
    int k;
    int Front = -1;
    int Rear = -1;
    public MyCircularQueue(int k) {
        q=new int[k];
        this.k=k;
    }
    
    public boolean enQueue(int value) {
        if((Rear+1)%k==Front){
            return false;
        }
        else if( Front==-1){
            Front=0;
            Rear=0;
            q[Rear]=value;

        }
        else{
            Rear=(Rear+1)%k;
            q[Rear]=value;
        }
        return true;
    }
    
    public boolean deQueue() {
        if(Front==-1){
            return false;
        }
        else if(Front==Rear){
            Front=-1;
            Rear=-1;
        }
        else{
            Front=(Front+1)%k;
        }
        return true;
    }
    
   public int Front() {
        if (Front == -1) {
            return -1;
        }
        return q[Front];
    }

    public int Rear() {
        if (Rear == -1) {
            return -1;
        }
        return q[Rear];
    }
    
    public boolean isEmpty() {
        if(Front==-1){
            return true;
        }
        return false;
    }
    
    public boolean isFull() {
         if((Rear+1)%k==Front){
            return true;
        }
        return false;
    }
}
