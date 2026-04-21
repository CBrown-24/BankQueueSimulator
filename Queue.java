package newnewclass;

public class Queue {
	
	static class Node {
		int data;
		Node next;
		
		Node(int data) {
			this.data = data;
			this.next = null;
			
		}
	}
	
	
		private Node front;
		private Node rear;
		private int size;
	
		
		public  Queue() {
			front = null;
			rear = null;
			size = 0;
		}
		
		public void enqueue(int data) {
			Node newNode = new Node(data);
			
			if (rear == null) {
				front = rear = newNode;
			} else {
				rear.next = newNode;
				rear = newNode;
			}
			size++;
		}
		
		public Integer dequeue() {
			if (front == null) return null;
			
			Node temp = front;
			front = front.next;
			
			if (front == null) {
				rear = null;
			}
			
			size--;
			return temp.data;
		}
		
		public Integer peek() {
			return (front != null) ? front.data : null;
		}
		
		public boolean isEmpty() {
			return size == 0;
		}
		
		public int getSize() {
			return size;
		}
	
	public static void main (String[] args) {
		Queue q = new Queue();
		
		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		
		System.out.println("Removed: " + q.dequeue());
		System.out.println("Front: " + q.peek());
		System.out.println("Empty? " + q.isEmpty());
		System.out.println("Size: " + q.getSize());
	}
}
