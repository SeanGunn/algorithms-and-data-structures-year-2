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
public class QueueNode {
    String key; 
    QueueNode next; 
      
    // constructor to create a new linked list node 
    public QueueNode(String key) { 
        this.key = key; 
        this.next = null; 
    } 
}
