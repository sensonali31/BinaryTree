
public class BinarySearchTreeM1V3 {
Node root;
    
    public BinarySearchTreeM1V3() {
        this.root = null;
    }
    
    // Main delete method
    public void delete(int value) {
        root = deleteNode(root, value);
    }
    
    // Recursive delete implementation
    private Node deleteNode(Node node, int value) {
        // Base case: tree is empty
        if (node == null) {
            return null;
        }
        
        // Traverse to find the node to delete
        if (value < node.data) {
            node.left = deleteNode(node.left, value);
        } else if (value > node.data) {
            node.right = deleteNode(node.right, value);
        } else {
            // Node found - handle three cases
            
            // Case 1: Leaf node (no children)
            if (node.left == null && node.right == null) {
                return null;
            }
            
            // Case 2: Node with one child
            if (node.left == null) {
                return node.right;  // Return right child
            }
            if (node.right == null) {
                return node.left;   // Return left child
            }
            
            // Case 3: Node with two children
            // Find in-order successor (minimum in right subtree)
            int successorValue = findMin(node.right);
            
            // Replace node's value with successor's value
            node.data = successorValue;
            
            // Delete the successor from right subtree
            node.right = deleteNode(node.right, successorValue);
        }
        
        return node;
    }
    
    // Helper method to find minimum value in a subtree
    private int findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.data;
    }
    
    // Helper method for in-order traversal (for testing)
    public void inorderTraversal(Node node) {
        if (node != null) {
            inorderTraversal(node.left);
            System.out.print(node.data + " ");
            inorderTraversal(node.right);
        }
    }
    
    // Test the deletion implementation
    public static void main(String[] args) {
    	BinarySearchTreeM1V3 bst = new BinarySearchTreeM1V3();
        
        // Build sample tree
        bst.root = new Node(50);
        bst.root.left = new Node(30);
        bst.root.right = new Node(70);
        bst.root.left.left = new Node(20);
        bst.root.left.right = new Node(40);
        bst.root.right.left = new Node(60);
        bst.root.right.right = new Node(80);
        
        System.out.println("Original tree (in-order):");
        bst.inorderTraversal(bst.root);
        System.out.println();
        
        // Test Case 1: Delete leaf node (20)
        System.out.println("\nDeleting leaf node 20:");
        bst.delete(20);
        bst.inorderTraversal(bst.root);
        System.out.println();
        
        // Test Case 2: Delete node with one child (30)
        System.out.println("\nDeleting node with one child (30):");
        bst.delete(30);
        bst.inorderTraversal(bst.root);
        System.out.println();
        
        // Test Case 3: Delete node with two children (50)
        System.out.println("\nDeleting node with two children (50):");
        bst.delete(50);
        bst.inorderTraversal(bst.root);
        System.out.println();
    }
}
