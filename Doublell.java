class Node{//node class assigning prev,next,data
    int data;
    Node next;
    Node prev;
    Node(int data){ //constructor used to initialize
        this.prev=prev;
        this.data=data;
        this.next=null;
    }
}
class doublylinkedlistd{//methods class used to perform operations PRIVATE uses variables within class only (to restrict access from outside the class)
    private Node head=null;//head and tail used to track first node
    private Node tail=null;//tail=null used to track last node
    public void insertattail(int data){//insert at last
        Node newnode=new Node(data);
        if(tail==null){
            head=tail=newnode;
            return;
        }
        tail.next=newnode;
        newnode.prev=tail;
        tail=newnode;
    }
    public void addatfront(int data){//insert at first add elements at first
        Node newnode=new Node(data);
        if(head==null){
            head=tail=newnode;
            return;
        }
        newnode.next=head;
        head.prev=newnode;
        head=newnode;
    }
public void displayforward(){ //forward traversal 10-->20
    if(head==null){
        System.out.println("empty");
        return;
    }
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+"--> ");
        temp=temp.next;
    }
    System.out.println("null");
}
public void displaybackward(){//backward travessal 20<--10
    if(tail==null){
        System.out.println("empty");
        return;
    }
    Node temp=tail;
    while(temp!=null){
        System.out.print(temp.data+"<--");
        temp=temp.prev;
    }
    System.out.println("null");
}
public void deleteatlast(){
    //to delete at last
    if(tail==null){/* another method if(tail==null){ s.o.pln(nodata);return;tail=tail.prev; if(tail!=null){tail.next=null;}else{head=null;}*/
      System.out.println("list is empty");
    }
    if(head==tail){
        head=tail=null;
        return;
    }
    tail=tail.prev;
    tail.next=null;
}
public void deleteatfirst(){ //delete at first
    if(head==null){
        System.out.println("list is empty");
    }
    if(head==tail){
        head=tail=null;
        return;
    }
    head=head.next;
    head.prev=null;
}
}
public class Doublell{
    public static void main(String args[]){
        doublylinkedlistd dll=new doublylinkedlistd();
        dll.insertattail(10);//insert at last 10
        dll.insertattail(20);//insert at last  10 20
        dll.addatfront(5);//insert at first 5 10 20
        dll.displayforward();//forward display 5-->10-->20-->
        dll.deleteatfirst();//delete at first 10 20
        dll.displayforward();//forward display 10-->20-->
        dll.deleteatlast();//delete at last 10
        dll.displayforward();//forward display 10-->
        dll.insertattail(30);//insert at last 10 30
     dll.displaybackward();//backward display 30<--10<--
    }
    }