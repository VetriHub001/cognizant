package BetterTommorow;
// import javax.swing.tree.TreeNode;
import java.util.List;
import java.util.Queue;
import java.util.ArrayList;
import java.util.LinkedList;

public class BinarySearchTree{
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }
    TreeNode root;

    BinarySearchTree(int value){
        this.root = new TreeNode(value);
    }

    public TreeNode insert(int value){
        return insert(this.root, value);
    }

    // public List<Integer> inorder(){
    //     List<Integer> list = new ArrayList<>();
    //     inorder(this.root, list);
    //     return list;
    // }

    private TreeNode insert(TreeNode root, int value){
        if(root == null){
            return new TreeNode(value);
        }
        if(value < root.val){
            root.left = insert(root.left, value);
        }else{
            root.right = insert(root.right, value);
        }
        return root;
    }

    private int findMin(TreeNode root) {
        int minValue = root.val;
        while (root.left != null) {
            minValue = root.left.val;
            root = root.left;
        }
        return minValue;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null){
            return null;
        }
        if(key < root.val){
            root.left = deleteNode(root.left, key);
        }else if(key > root.val){
            root.right = deleteNode(root.right, key);
        }else{
            if(root.left == null){
                return root.right;
            }else if(root.right == null){
                return root.left;
            }
            root.val = findMin(root.right);
            root.right = deleteNode(root.right, root.val);
        }
        return root;
    }

    public TreeNode search(TreeNode root, int value){
        if(root == null || root.val == value){
            return root;
        }
        if(value < root.val){
            return search(root.left, value);
        }else{
            return search(root.right, value);
        }
    }
    public TreeNode search(int value){
        return search(this.root, value);
    }
    

    private void inorder(TreeNode root,List<Integer> list){
        if(root == null){
            return;
        }
        inorder(root.left,list);
        list.add(root.val);
        inorder(root.right,list);
    }

//.............................. Distance Between 2 nodes functions..............

    public boolean isNodeExist(TreeNode root, int value){
        if(root == null){
            return false;
        }
        if(root.val == value){
            return true;
        }
        if(value < root.val){
            return isNodeExist(root.left, value);
        }else{
            return isNodeExist(root.right, value);
        }
    }

    public TreeNode findLCA(TreeNode root, int n1, int n2){
        if(root == null){
            return null;
        }
        if(root.val > n1 && root.val > n2){
            return findLCA(root.left, n1, n2);
        }
        if(root.val < n1 && root.val < n2){
            return findLCA(root.right, n1, n2);
        }
        return root;
    }

    public int findLevel(TreeNode root, int value, int level){
        if(root == null){
            return -1;
        }
        if(root.val == value){
            return level;
        }
        int left = findLevel(root.left, value, level+1);
        if(left == -1){
            return findLevel(root.right, value, level+1);
        }
        return left;
    }

    public int findDistance(TreeNode root, int n1, int n2){
        TreeNode lca = findLCA(root, n1, n2);
        int d1 = findLevel(lca, n1, 0);
        int d2 = findLevel(lca, n2, 0);
        return d1 + d2;
    }


//....................449.Leetcode serialize and deserialize.............

    public String serialize(TreeNode root) {

        if(root == null){
            return "#";
        }

        StringBuilder result = new  StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);
        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            if(node == null){
                result.append("#$");
            }else{
                result.append(node.val+"$");
                queue.offer(node.left);
                queue.offer(node.right);
            }
        }
        return result.toString();
    }

    public TreeNode deserialize(String serializedstring) {
        if(serializedstring.equals("#")){
            return null;
        }

        String[] stringNodes = serializedstring.split("\\$");   // Split by $ sign   eg:[50,20,50,10,50,50,50,#,#,50,#,#,#,#]
        Queue<TreeNode> queue = new LinkedList<>();

        TreeNode root = new TreeNode(Integer.parseInt(stringNodes[0]));
        queue.add(root);//we can use "offer" or "add"

        for(int i=1; i<stringNodes.length; i++){
            TreeNode parent = queue.poll();

            if(!stringNodes[i].equals("#")){
                TreeNode left = new TreeNode(Integer.parseInt(stringNodes[i]));
                parent.left = left;
                queue.offer(left);
            }
            if(!stringNodes[++i].equals("#")){
                TreeNode right = new TreeNode(Integer.parseInt(stringNodes[i]));
                parent.right = right;
                queue.offer(right);
            }
        }
        return root;
    }

//.................................Main Function ..................................................................
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree(20);
        
        // Test insertion
        bst.insert(10);
        bst.insert(30); 
        bst.insert(5);
        bst.insert(15);
        bst.insert(25);
        bst.insert(35);
        
        // Test inorder traversal
        List<Integer> inorderResult = new ArrayList<>();
        bst.inorder(bst.root, inorderResult);
        System.out.println("Inorder traversal before deletion: " + inorderResult);
        
        // Test search
        TreeNode found = bst.search(15);
        System.out.println("Search for 15: " + (found != null ? "Found" : "Not found"));
        
        // Test deletion
        bst.deleteNode(bst.root, 30);
        
        // Check tree after deletion
        inorderResult.clear();
        bst.inorder(bst.root, inorderResult);
        System.out.println("Inorder traversal after deletion: " + inorderResult);
    }

}