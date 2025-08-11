package PT.SingleLinkedList;

import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Sll list = new Sll();
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Element of the Linked List: ");
        int n = input.nextInt();
        while (n>0){
            list.insertlast(n);
            n = input.nextInt();
        }
        list.display();
        System.out.println("The Maximum Node of the Linked List : "+list.Max());
        System.out.println("The Minimum Node of the Linked List : "+list.Min());
    }
}

class Sll{
    static class Node{ 
        int data;
        Node next;
        Node(int val){
            data = val;
            next = null;
        }
    }
    Node head;
    Sll(){
        head = null;
    }

    public int Max(){
        int max = head.data;
        Node temp = head;
        while (temp != null){
            if(temp.data > max){
                max = temp.data;
            }
            temp = temp.next;
        }
        return max;
    }

    public int Min(){
        int min = head.data;
        Node temp = head;
        while (temp != null){
            if(min > temp.data){
                min = temp.data;
            }
            temp = temp.next;
        }
        return min;
    }

    public void insertfront(int val){
        Node newnode = new Node(val);
        if (head != null) {
            newnode.next = head;
        }
        head = newnode;
    }

    public void insertmid(int pos, int val){
        Node newnode = new Node(val);
        Node temp = head;
        for (int i = 1; i < pos-1 ; i++) {
            temp = temp.next;
        }
        newnode.next = temp.next;
        temp.next = newnode;
    }

    public void insertlast(int val){
        Node newnode = new Node(val);
        if( head == null){
            head = newnode;
        }else{
            Node temp = head;
            while (temp.next != null){
                temp = temp.next;
            }
            temp.next = newnode;
        }
    }


    public void deletefront(){
        head = head.next;
    }

    public void deleteAtPosition(int pos) {
        if (pos == 1) {
            head = head.next;
            return;
        }
        Node temp = head;
        for (int i = 1; temp != null && i < pos - 1; i++) {
            temp = temp.next;
        }
        if (temp == null || temp.next == null) {
            System.out.println("Position out of range.");
            return;
        }
        temp.next = temp.next.next;
    }

    public void deleteLast() {
        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    public void display(){
        Node temp = head;
        while(temp != null){
            if(temp.next!=null) {
                System.out.print(temp.data + "<--->");
            }
            else{
                System.out.print(temp.data);
            }
            temp = temp.next;
        }
        System.out.println("\n");
    }
}
