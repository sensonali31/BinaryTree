
public class BinarySearchTreeM2V3 {
	    Node root;
	    
	    public BinarySearchTreeM2V3() {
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
	    
	    // Calculate tree height
	    public int height() {
	        return heightHelper(root);
	    }
	    
	    private int heightHelper(Node node) {
	        if (node == null) return 0;
	        return Math.max(heightHelper(node.left), heightHelper(node.right)) + 1;
	    }
	    
	    // Count nodes
	    public int countNodes() {
	        return countNodesHelper(root);
	    }
	    
	    private int countNodesHelper(Node node) {
	        if (node == null) return 0;
	        return 1 + countNodesHelper(node.left) + countNodesHelper(node.right);
	    }
	    
	    // Calculate average depth
	    public double averageDepth() {
	        int[] result = new int[2]; // [total depth, node count]
	        averageDepthHelper(root, 0, result);
	        return result[1] > 0 ? (double) result[0] / result[1] : 0;
	    }
	    
	    private void averageDepthHelper(Node node, int depth, int[] result) {
	        if (node == null) return;
	        result[0] += depth;
	        result[1]++;
	        averageDepthHelper(node.left, depth + 1, result);
	        averageDepthHelper(node.right, depth + 1, result);
	    }
	    
	    // Search with path tracking
	    public int searchWithPathLength(int target) {
	        return searchPathLengthHelper(root, target, 1);
	    }
	    
	    private int searchPathLengthHelper(Node node, int target, int depth) {
	        if (node == null) {
	            return -1; // Not found
	        }
	        
	        if (target == node.data) {
	            return depth;
	        } else if (target < node.data) {
	            return searchPathLengthHelper(node.left, target, depth + 1);
	        } else {
	            return searchPathLengthHelper(node.right, target, depth + 1);
	        }
	    }
}
