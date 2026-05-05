
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
		
		// adds node to the rear of the queue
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
		
		// removes node from the front of the queue and returns its data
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
		
		// returns the data of the front node without removing it
		public Integer peek() {
			return (front != null) ? front.data : null;
		}
		
		// checks if the queue is empty
		public boolean isEmpty() {
			return size == 0;
		}
		
		// returns the size of the queue
		public int getSize() {
			return size;
		}
	
	public static void main(String[] args) {
		Queue q = new Queue();
		//example wait times for customers in minutes
		int[] waitTimes = {10, 16, 24};

		List<String> timelineJson = new ArrayList<>();
		List<String> customerJson = new ArrayList<>();

		timelineJson.add("{\"time\": 0, \"length\": 0}");

		for (int i = 0; i < waitTimes.length; i++) {
			q.enqueue(waitTimes[i]);
			timelineJson.add("{\"time\": " + (i + 1) + ", \"length\": " + q.getSize() + "}");
		}

		// Original lines 65-77 functionality
		System.out.println("Removed: " + q.dequeue());
		System.out.println("Front: " + q.peek());
		System.out.println("Empty? " + q.isEmpty());
		System.out.println("Size: " + q.getSize());

		// Reset queue to dequeue all for JSON output
		Queue q2 = new Queue();
		for (int w : waitTimes) q2.enqueue(w);

		double total = 0;
		int id = 1;
		while (!q2.isEmpty()) {
			int wait = q2.dequeue();
			total += wait;
			customerJson.add("{\"id\": " + id + ", \"waitTime\": " + wait + "}");
			id++;
		}

		double avg = total / waitTimes.length;

		StringBuilder json = new StringBuilder();
		json.append("{\n");
		json.append("  \"averageWaitTime\": ").append(String.format("%.2f", avg)).append(",\n");
		json.append("  \"customers\": [\n    ").append(String.join(",\n    ", customerJson)).append("\n  ],\n");
		json.append("  \"queueLengthTimeline\": [\n    ").append(String.join(",\n    ", timelineJson)).append("\n  ]\n}");

		try (FileWriter fw = new FileWriter("results.json")) {
			fw.write(json.toString());
			System.out.println("results.json written successfully.");
		} catch (IOException e) {
			System.err.println("Error writing results.json: " + e.getMessage());
		}
	}
}