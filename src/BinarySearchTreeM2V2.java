
public class BinarySearchTreeM2V2 {
	Node root;
    
    public BinarySearchTreeM2V2() {
        this.root = null;
    }
    
    // Insert method
    public void insert(int value) {
        root = insertHelper(root, value);
    }
    
    private Node insertHelper(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        
        if (value < node.data) {
            node.left = insertHelper(node.left, value);
        } else if (value > node.data) {
            node.right = insertHelper(node.right, value);
        }
        
        return node;
    }
    
    // Search method
    public boolean search(int value) {
        return searchHelper(root, value);
    }
    
    private boolean searchHelper(Node node, int value) {
        if (node == null) {
            return false;
        }
        
        if (value == node.data) {
            return true;
        }
        
        if (value < node.data) {
            return searchHelper(node.left, value);
        }
        
        return searchHelper(node.right, value);
    }
    
    // Calculate tree height
    public int height() {
        return heightHelper(root);
    }
    
    private int heightHelper(Node node) {
        if (node == null) {
            return 0;
        }
        
        int leftHeight = heightHelper(node.left);
        int rightHeight = heightHelper(node.right);
        
        return Math.max(leftHeight, rightHeight) + 1;
    }
    
    // Count total nodes
    public int countNodes() {
        return countNodesHelper(root);
    }
    
    private int countNodesHelper(Node node) {
        if (node == null) {
            return 0;
        }
        
        return 1 + countNodesHelper(node.left) + countNodesHelper(node.right);
    }
}
