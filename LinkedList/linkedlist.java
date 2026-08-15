package LinkedList;


//import Algorithms.Node;

//import java.util.Exceptions;

class Node{
	int data;
	Node next;
	public Node(int data) {
		this.data=data;
		this.next=null;
	}
}


class LinkedList{
	Node head;
	
	void add(int data) {
		Node node = new Node(data);
		if(this.head==null) {
			this.head=node;
		}else {
			Node curr_node=this.head;
			while(curr_node.next !=null) {
				curr_node=curr_node.next;
			}
			curr_node.next=node;
		}
	}
		
	void printLinkedList() {
		Node curr_node=this.head;
		while(curr_node != null) {
			System.out.println(curr_node.data);
			curr_node=curr_node.next;
		}
	}
	
	void addFirst(int data) {
		Node node = new Node(data);
		if(this.head==null) {
			this.head=node;
		}else{
			node.next=this.head;
			this.head=node;
		}
	}
	
	void insert(int data, int index) throws ArrayIndexOutOfBoundsException {
		Node node = new Node(data);
		Node curr_node=this.head;
		for(int i=0;  i<index-1; i++) {
			curr_node=curr_node.next;
		}
		
		node.next=curr_node.next;
		curr_node.next=node;
	}
	
	void remove() {
		Node curr_node=this.head;
		if(curr_node.next==null) {
			this.head=null;
		}else {
			while(curr_node.next.next != null) {
			curr_node=curr_node.next;
			}
		}
		curr_node.next=null;
	}
	
	void addAll(int[] arr) {
		
		for(int ele:arr) {
			add(ele);
		}
	}
	
	int findIndex(int num) {
		int n=0;
		Node curr_node=this.head;
		while(curr_node != null) {
			if(curr_node.data==num) {
				return n;
			}
			curr_node=curr_node.next;
			n++;
		}
		return -1;
	}
	  
	
}

public class linkedlist{

	public static void main(String[] args) {
		LinkedList l1= new LinkedList();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		
//		l1.addFirst(5);
//		l1.addFirst(1);
//		l1.insert(7,2);
//		l1.insert(15, 2) ;
		
		l1.remove();
		l1.remove();
		
//		int[] arr= {20,25,30};
//		l1.addAll(arr);
		
//		System.out.println(l1.findIndex(31));
		
		
		System.out.println();
		l1.printLinkedList();

	}

}

