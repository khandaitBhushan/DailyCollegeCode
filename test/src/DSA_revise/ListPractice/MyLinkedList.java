package DSA_revise.ListPractice;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }

    Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }
}

class MyLinkList {
    int length;
    Node head, tail;

    MyLinkList() {
        this.length = 0;
        this.head = null;
        this.tail = null;
    }

    public int size(){
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public void addFirst(int data) {
        if (isEmpty()) {
            head = new Node(data);
            tail = head;
        } else {
//            head = new Node(data,head);
            Node temp = new Node(data);
            temp.next = head;
            head = temp;
        }
        length++;
    }

    public void addLast(int data) {
        if (isEmpty()) {
            addFirst(data);
        } else {
//            head = new Node(data,head);
            Node temp = new Node(data);
            tail.next = temp;
            tail = temp;
            length++;
        }
    }

    void deleteFirst() {
        if (isEmpty()) {
            throw new NullPointerException("List is empty, cannot delete element");
        } else {
            length--;
            head = head.next;
        }
    }

    void deleteLast() {
        if (isEmpty()) {
            throw new NullPointerException("List is empty, cannot delete element");
        }
        else if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next != tail){
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
        }
        length--;
    }

    void search(int data){
        if(isEmpty()){
            System.out.println(data + " is not found, list is empty");
        }
        else{
            Node temp = head;
            while (temp!=null){
                if(temp.data==data){
                    System.out.println(data+" found in a list");
                    return;
                }
                temp = temp.next;
            }
        }
    }
    void display(){
        if(isEmpty()){
            System.out.println(" list is empty");
        }
        else{
            Node temp = head;
            while (temp!=null){
                System.out.print(temp.data+", ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
}

public class MyLinkedList {
    public static void main(String[] args) {
        MyLinkList l = new MyLinkList();
        System.out.println(l.size());
        System.out.println(l.isEmpty());
        l.addLast(1);
        l.display();
        l.addLast(2);
        l.display();
        l.addLast(3);
        l.display();
        l.addFirst(0);
        l.display();
        l.deleteLast();
        l.deleteFirst();
        l.display();
        l.deleteFirst();
        l.deleteFirst();
        l.deleteFirst();
        System.out.println(l.size());
        System.out.println(l.isEmpty());
    }
}
