/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package linkedlistandqueue;

/**
 *
 * @author sean
 */
public class Queue {
    QueueNode front, rear; 
       
    public Queue() { 
        this.front = this.rear = null; 
    } 
       
    // Method to add an key to the queue.   
    void enqueue(String key) 
    { 
          
        // Create a new LL node 
        QueueNode temp = new QueueNode(key); 
       
        // If queue is empty, then new node is front and rear both 
        if (this.rear == null) 
        { 
           this.front = this.rear = temp; 
           return; 
        } 
       
        // Add the new node at the end of queue and change rear 
        this.rear.next = temp; 
        this.rear = temp; 
    } 
       
    // Method to remove an key from queue.   
    QueueNode dequeue() 
    { 
        // If queue is empty, return NULL. 
        if (this.front == null) 
           return null; 
       
        // Store previous front and move front one node ahead 
        QueueNode temp = this.front; 
        this.front = this.front.next; 
       
        // If front becomes NULL, then change rear also as NULL 
        if (this.front == null) 
           this.rear = null; 
        return temp; 
    } 
}
