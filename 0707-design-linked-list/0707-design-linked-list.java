
class MyLinkedList {
    class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
    } 
    int size;
    node head;
    public MyLinkedList() {
        head= null;
        size=0;
    }
    
    public int get(int index) {
          if(index < 0 || index >= size) return -1;
        node temp= head;
        for(int i=0;i< index;i++){
            temp=temp.next;
        }
        return temp.val;
    }
    
    public void addAtHead(int val) {
        node temp=new node(val);
        temp.next=head;
        head=temp;
        size++;

    }
    
    public void addAtTail(int val) {
        node temp= new node(val);
        if(head==null) head=temp;
        else{  
            node tail= head;
            while(tail.next!=null){
                tail=tail.next;

            }
            tail.next= temp;
       
        }
        size++;
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0) index=0;
        if(index>size) return;
        if (index == 0) {
            addAtHead(val);
            return;
        }
        node temp=head;
        for(int i=0;i< index-1;i++){
            temp=temp.next;
        }
        node t= new node(val);
        t.next=temp.next;
        temp.next=t;
        size++;

    }
    
    public void deleteAtIndex(int index) {
         if (index < 0 || index >= size) {
            return;
        }
        if (index == 0) {
            head = head.next;
            size--;
            return;
        }
         node temp = head;

        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;

        size--;
    }
}


/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */