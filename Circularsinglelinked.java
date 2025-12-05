class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
    class CircularFun{
        private Node head;
        private Node tail;
        public void insertatend(int data){//inserting the node at end
            Node newNode=new Node(data);
            if(head==null){
                head=newNode;
                newNode.next=head;
                return;
            }
            Node temp=head;
            while(temp.next!=head){
                temp=temp.next;
            }
            temp.next=newNode;
            newNode.next=head;

        }
        public void insertFirst(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=newNode;
                newNode.next=head;
                return;

            }
            Node temp=head;
            while(temp.next!=head){
                temp=temp.next;
            }
            temp.next=newNode;
            newNode.next=head;
            head=newNode;
        }
        public void insertByposition(int position,int data){
            Node newNode=new Node(data);
            if(position==1){
                insertFirst(data);
                return;
            }
            Node temp=head;
            for(int i=1;i<position-1;i++){
                temp=temp.next;
                if(temp==head){
                    return;
                }

            }
            newNode.next=temp.next;
            temp.next=newNode;

        }
        public void deletefirst(){
           /*  if(head==null){
                System.out.println("is empty");
                return;
            }*/
            Node temp=head;
            while (temp.next != head) {
           temp = temp.next;
    }

    // temp is now the tail
    temp.next = head.next;  // tail.next should point to new head
    head = head.next;       // move head to next node
   

        }
        public void deletelast(){
            Node temp=head;
            while(temp.next!=head){
                temp=temp.next;
            }
            temp.next=head;


        }
        public void deletebyposition(int position){
            Node newNode=new Node(position);
            if(head==null){
                System.out.println("No data");
                return;
            }
            if(head.next==head){
                head=null;
                return;
            }
            Node temp=head;
            int count=0;
            while(count<position-1 && temp.next!=head){
                temp=temp.next;
                count++;
            }
            if(temp.next==head){
                System.out.println("Position out of bounds");
                return;

            }
            temp.next=temp.next.next;

        }
     
     public void display(){
        if(head==null){
            System.out.println("NO data");
            return;
        }
        Node temp=head;
        do { 
            System.out.print(temp.data+"-->");
            temp=temp.next;

            
        } 
        while (temp!=head);
        System.out.println();
        

     }
    
    }

public class Circularsinglelinked {
    public static void main(String args[]){
        CircularFun f=new CircularFun();
        f.insertatend(10);
         f.insertatend(20);
          f.insertatend(30);
          f.display();
        f.insertFirst(40);
          f.display();
          f.insertByposition(3,16);
          f.display();
          f.deletefirst();
          f.display();
          f.deletelast();
          f.display();




    }
    
}