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
public class DoubleLinkedListNode {
    String data; 
    DoubleLinkedListNode prev; 
    DoubleLinkedListNode next; 
  
    // Constructor to create a new node 
    // next and prev is by default initialized as null 
    DoubleLinkedListNode(String d) { data = d; } 
}
