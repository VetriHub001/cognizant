package BetterTommorow;
import java.util.ArrayList;
import java.util.List;

public class NAryTree {
    private static class TreeNode {
        int val;
        List<TreeNode> children;
        
        TreeNode(int val) {                    // Constructor for TreeNode
            this.val = val;                           
            this.children = new ArrayList<>();
        }
    }
//..........................Above is Tree Node.....................

    TreeNode root;
    NAryTree() {
        root = null;
    }

    void addChild(TreeNode parent, TreeNode child) {
        if (parent != null) {
            parent.children.add(child);
        }
    }
    void constructTree(){
        this.root = new TreeNode(1);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(4);
        
        this.root.children.add(node2);
        this.root.children.add(node3);
        this.root.children.add(node4);
        
        node2.children.add(new TreeNode(5));
        node2.children.add(new TreeNode(6));
        node2.children.add(new TreeNode(7));

        node3.children.add(new TreeNode(9));
        node3.children.add(new TreeNode(10));
        
        node4.children.add(new TreeNode(12));
        node4.children.add(new TreeNode(13));
        node4.children.add(new TreeNode(15));
    }
//....................PreOrder Traversal.......................

    void preOrder(TreeNode root){
        if(root == null){
            return;
        }
        System.out.println(root.val+" ");
        for(int i=0;i<root.children.size();i++){
            preOrder(root.children.get(i));
        }
    }

//...................InOrder Traversal........................

    void inOrder(TreeNode root){
        if(root == null){
            return;
        }
        int mid = root.children.size() / 2;
        for (int i = 0; i < mid; i++) {
            inOrder(root.children.get(i));
        }
        System.out.println(root.val + " ");
        for (int i = mid; i < root.children.size(); i++) {
            inOrder(root.children.get(i));
        }
    }

//...................PostOrder Traversal......................

    void postOrder(TreeNode root){
        if(root == null){
            return;
        }
        for(int i=0;i<root.children.size();i++){
            postOrder(root.children.get(i));
        }
        System.out.println(root.val+" ");
    }

//...................Level Order..............................
    void levelOrder(TreeNode root){
        if(root == null){
            return;
        }
        List<TreeNode> queue = new ArrayList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            TreeNode current = queue.remove(0);
            System.out.println(current.val+" ");
            for(int i=0;i<current.children.size();i++){
                queue.add(current.children.get(i));
            }
        }
    }

//...............................Main Method...................

    public static void main(String[] args) {
        NAryTree tree = new NAryTree();
        tree.constructTree();

        System.out.println("Preorder traversal:");
        tree.preOrder(tree.root);

        System.out.println("\nInorder traversal:");
        tree.inOrder(tree.root);
        
        System.out.println("\nPostorder traversal:");
        tree.postOrder(tree.root);

        System.out.println("\nLevelOrder traversal:");
        tree.levelOrder(tree.root);

    }
    
}
