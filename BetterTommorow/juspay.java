package BetterTommorow;

import java.util.ArrayList;

public class juspay {

    static class Node{
        int val;
        boolean islock;
        boolean islockable;
        Node parent;
        int data;
        ArrayList<Node> children;
        
        Node(int val){
            this.data = val;
            this.children = new ArrayList<>();
            this.islock = false;
            this.islockable = true;
    
        }
        Node(int val,Node parent){
            this.data = val;
            this.children = new ArrayList<>();
            this.islock = false;
            this.islockable = true;
    
        }
    }
//.............Above is the Structure ............................................................

    boolean islock(Node root){
            return root.islock;
    }

    void lock(Node root){
        if (!root.islockable) return;
        if(islock(root)) return;

        root.islock = true;

        Node current = root.parent;
        //check if any parent was locked
        while (current != null) {
            if (current.islock) return;
            current = current.parent;
        }
        //inform all parents the node was locked
        current = root.parent;
        while (current != null) {
            current.islockable = false;
            current = current.parent;
        }
    }

    void unlock(Node root){
        if(!root.islock) return;
        Node current = root.parent;
        while(current!=null){
            current.islockable = true;
            current = current.parent; 
        }
    }

}
