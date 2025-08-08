package BetterTommorow;

public class AVL {
    private static class TreeNode{
        int val, height;
        TreeNode left, right;
        TreeNode(int val){
            this.val = val;
            this.height = 1;
        }
    }
    private TreeNode root;
    AVL(){
        this.root = null;
    }

    int height(TreeNode root){
        if( root == null) return -1;                 //if  we need edge count return -1 ,if we need node count return 0
        int left = height(root.left);
        int right = height(root.right);
        
        return 1 + Math.max(left, right);
    }

    private TreeNode insert (TreeNode root, int val){
        if(root == null)    return new TreeNode(val);
        if(val < root.val) {
            root.left = insert(root.left, val);
        }else if(val > root.val) {
            root.right = insert(root.right, val);
        }
        return rotate(root);
    }

    private TreeNode rotateRight(TreeNode root){
        TreeNode newRoot = root.left;
        root.left = newRoot.right;
        newRoot.right = root;

        root.height = 1 + Math.max(height(root.left), height(root.right));
        newRoot.height = 1 + Math.max(height(newRoot.left), height(newRoot.right));

        return newRoot;
    }
    
    private TreeNode rotateLeft(TreeNode root){
        TreeNode newRoot = root.right;
        root.right = newRoot.left;
        newRoot.left = root;

        root.height = 1 + Math.max(height(root.left), height(root.right));
        newRoot.height = 1 + Math.max(height(newRoot.left), height(newRoot.right));

        return newRoot;
    }
    
    TreeNode rotate(TreeNode root){

        if(height(root.left) - height(root.right) >1 ){

            if(height(root.left.left) -height(root.left.right)> 0){
                return rotateRight(root);
            }
            if(height(root.left.left) -height(root.left.right)< 0){
                root.left = rotateLeft(root.left);
                return rotateLeft(root);
            }
        }
        
        if(height(root.left) - height(root.right) <-1){

            //Right-Right
            if(height(root.right.left) -height(root.right.right)<0){
                return rotateLeft(root);
            }
            //Right-Left
            if(height(root.right.left) -height(root.right.right)>0){
                root.right = rotateLeft(root.right);
                return rotateLeft(root);
            }
        }
        return root;
    }

    public int height(){
        return height(this.root);
    }

    public void insert(int val){
        root = insert(root, val);
    }    
    public static void main(String[] args) {
        AVL avl = new AVL();

        for(int i=1;i<5;i++){
            avl.insert(i);
        }
        System.out.println(avl.height());
    }

}
