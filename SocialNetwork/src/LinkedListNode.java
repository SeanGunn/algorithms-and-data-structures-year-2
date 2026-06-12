/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


/**
 *
 * @author sean
 */
public class LinkedListNode {
    String data; 
    int weightData;
    LinkedListNode next; 
  
    // Constructor to create a new node 
    // next and prev is by default initialized as null 
    LinkedListNode(int weight) { 
        weightData = weight;
    } 
    public void setData(String Data){
        data = Data;
    }
    public String getData(){
        return data;
    }