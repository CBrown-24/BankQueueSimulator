<<<<<<< HEAD
package newnewclass;

class Node {
	constructor(data) {
		this.data = data;
		this.next = null;
	}
}

class Queue {
     constructor() {
    	 this.front = null;
    	 this.rear = null;
    	 this.size = 0;
     }
     
     enqueue (data) {
    	 const newNode = new Node(data);
    	 if (this.rear === null) {
    		 this.front = this.rear = newNode;
    	 } else {
    		 this.rear.next = newNode;
    		 this.rear = newNode;
    	 }
    	 this.size++;
     }
     
     dequeue() 
}
=======
package newnewclass;

class Node {
	constructor(data) {
		this.data = data;
		this.next = null;
	}
}

class Queue {
     constructor() {
    	 this.front = null;
    	 this.rear = null;
    	 this.size = 0;
     }
     
     enqueue (data) {
    	 const newNode = new Node(data);
    	 if (this.rear === null) {
    		 this.front = this.rear = newNode;
    	 } else {
    		 this.rear.next = newNode;
    		 this.rear = newNode;
    	 }
    	 this.size++;
     }
     
     dequeue() 
}
>>>>>>> 890ef7fc2f6a3f46e7553ac57f941b63a15ba5c1
