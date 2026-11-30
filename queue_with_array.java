import java.util.*;
public class Queueusingarray {


//     representation of queue with array
    static class  queue{


            private int[] arr;
            private int capacity;
            private int front;
            private int rear;

            public queue(int capacity){
                this.capacity=capacity;
                this.arr=new int[capacity];
                this.front=0;
                this.rear=-1;
            }
            public void enque(int val){
                /// edge case
                if(rear==arr.length-1){
                    System.out.println("queue is full");
                    return;
                }

                arr[++rear]=val;

            }
            public void deque(){
                //edge case
                if(front==arr.length-1){
                    System.out.println("queue is empty");
                    return;
                }
                arr[front]=-1;
                front++;
            }
            public int peek(){
                if (front == -1) {
                    System.out.println("Queue is Empty");
                    return -1;
                }

                return arr[front];
            }
            public boolean isempty() {
                if (rear == -1) {
                    return true;
                }
                return false;
            }
            public int size(){

                return rear+1;
            }


        }
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
         queue q=new queue(5);
         q.enque(10);
//         q.enque(20);
//         q.enque(30);
//         q.enque(40);
//         q.enque(50);
//         q.deque();
//         int x=q.size();
        boolean x=q.isempty();
        System.out.print(x);

    }
}
