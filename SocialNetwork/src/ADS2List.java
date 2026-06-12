class ADS2List {
    LinkedListNode head;
    
    ADS2List(int weight ,String Name) {
        LinkedListNode new_node = new LinkedListNode(weight); 
        new_node = head;
        head.setData(Name);
        new_node.next = null;
    }
    
    public ADS2List insert(ADS2List list, int weight ,String data) 
    { 
        LinkedListNode new_node = new LinkedListNode(weight); 
        new_node.next = null; 
        if (list.head == null) { 
            list.head = new_node; 
            list.head.setData(data);
        } 
        else { 
            LinkedListNode last = list.head; 
            while (last.next != null) { 
                last = last.next; 
            } 
            last.next = new_node; 
            last.next.setData(data);
        } 
        return list; 
    }
    
    public static ADS2List deleteByKey(ADS2List list, String key) 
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
    
    public static ADS2List deleteAtPosition(ADS2List list, int index) 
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
  
    public void printList(ADS2List list) 
    { 
        LinkedListNode currNode = list.head; 
        System.out.print("LinkedList: "); 
        while (currNode != null) { 
            System.out.print(currNode.data + " "); 
            currNode = currNode.next; 
        } 
    } 
}
