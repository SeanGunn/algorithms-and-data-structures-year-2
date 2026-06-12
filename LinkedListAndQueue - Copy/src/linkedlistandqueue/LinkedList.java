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
public class LinkedList {
    LinkedListNode head;
    
    public LinkedList insert(LinkedList list, String data) 
    { 
        LinkedListNode new_node = new LinkedListNode(data); 
        new_node.next = null; 
        if (list.head == null) { 
            list.head = new_node; 
        } 
        else { 
            LinkedListNode last = list.head; 
            while (last.next != null) { 
                last = last.next; 
            } 
            last.next = new_node; 
        } 
        return list; 
    }
    
    public static LinkedList deleteByKey(LinkedList list, String key) 
    { 
        LinkedListNode currNode = list.head, prev = null; 
        if (currNode != null && currNode.data == key) { 
            list.head = currNode.next;
            System.out.println(key + " found and deleted"); 
            return list; 
        }
        while (currNode != null && currNode.data != key) { 
            prev = currNode; 
            currNode = currNode.next; 
        } 
        if (currNode != null) { 
            prev.next = currNode.next; 
            System.out.println(key + " found and deleted"); 
        } 
        if (currNode == null) { 
            System.out.println(key + " not found"); 
        } 
        return list; 
    }
    
    public static LinkedList deleteAtPosition(LinkedList list, int index) 
    { 
        LinkedListNode currNode = list.head, prev = null; 
        if (index == 0 && currNode != null) { 
            list.head = currNode.next; // Changed head 
            System.out.println(index + " position element deleted"); 
            return list; 
        } 
        int counter = 0; 
        while (currNode != null) { 
            if (counter == index) { 
                prev.next = currNode.next; 
                System.out.println(index + " position element deleted"); 
                break; 
            } 
            else { 
                prev = currNode; 
                currNode = currNode.next; 
                counter++; 
            } 
        } 
        if (currNode == null) { 
            System.out.println(index + " position element not found"); 
        } 
        return list; 
    } 
  
    public void printList(LinkedList list) 
    { 
        LinkedListNode currNode = list.head; 
        System.out.print("LinkedList: "); 
        while (currNode != null) { 
            System.out.print(currNode.data + " "); 
            currNode = currNode.next; 
        } 
    } 
}
