class Node
{
    int data;
    Node next;
     Node(int data){
        this.data=data;
        this.next=null;
    }
}
class FuntionList{            //class for function
 private Node front=null;
 private Node rear=null;
 public void Enqueue(int data){     //adding function
    Node newNode=new Node(data);    //Node ki  newNode ane variable ni create cheyali
    if(rear==null){
        rear=front=newNode;
        return;
    }
    rear.next=newNode;
    rear=newNode;
 }
 public void dequeue(){         //delete function
    if(front==null){
        System.out.println("Empty");
        return;
    }
    front=front.next;
    if(front==null){
        rear=null;
    }
 }
 public void frontValue(){
    if(front==null){
        System.out.println("queue is empty");
    }
    else{
        System.out.println(front.data);
    }


 }
 public void display()
 {
    Node temp=front;
    while(temp!=null){
        System.out.print(temp.data+"->");
        temp=temp.next;
     }
     System.out.println("null");
 }


}
public class Queue{
    public static void main(String args[]){
        FuntionList f=new FuntionList();
        f.Enqueue(10);
        f.Enqueue(20);
        f.Enqueue(30);
        f.display();
        f.frontValue();
        //f.display();
        f.dequeue();
        f.display();


    }
}