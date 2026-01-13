
public class StandardBSTM3V2 {
	    BSTNode root;
	    private int comparisonCount;
	    
	    public void insert(int value) {
	        root = insertHelper(root, value);
	    }
	    
	    private BSTNode insertHelper(BSTNode node, int value) {
	        if (node == null) {
	            return new BSTNode(value);
	        }
	        if (value < node.data) {
	            node.left = insertHelper(node.left, value);
	        } else if (value > node.data) {
	            node.right = insertHelper(node.right, value);
	        }
	        return node;
	    }
	    
	    public boolean search(int value) {
	        comparisonCount = 0;
	        return searchHelper(root, value);
	    }
	    
	    private boolean searchHelper(BSTNode node, int value) {
	        if (node == null) return false;
	        comparisonCount++;
	        if (value == node.data) return true;
	        if (value < node.data) return searchHelper(node.left, value);
	        return searchHelper(node.right, value);
	    }
	    
	    public int getLastComparisonCount() {
	        return comparisonCount;
	    }
	    
	    public int getHeight() {
	        return heightHelper(root);
	    }
	    
	    private int heightHelper(BSTNode node) {
	        if (node == null) return 0;
	        return Math.max(heightHelper(node.left), heightHelper(node.right)) + 1;
	    }
	    
	    public int countNodes() {
	        return countHelper(root);
	    }
	    
	    private int countHelper(BSTNode node) {
	        if (node == null) return 0;
	        return 1 + countHelper(node.left) + countHelper(node.right);
	    }
	    
	    public double getAverageDepth() {
	        int[] result = new int[2];
	        averageDepthHelper(root, 1, result);
	        return result[1] > 0 ? (double) result[0] / result[1] : 0;
	    }
	    
	    private void averageDepthHelper(BSTNode node, int depth, int[] result) {
	        if (node == null) return;
	        result[0] += depth;
	        result[1]++;
	        averageDepthHelper(node.left, depth + 1, result);
	        averageDepthHelper(node.right, depth + 1, result);
	    }
	    
	    public void printTree() {
	        System.out.println("Standard BST Structure:");
	        printTreeHelper(root, "", true);
	    }
	    
	    private void printTreeHelper(BSTNode node, String prefix, boolean isLast) {
	        if (node != null) {
	            System.out.println(prefix + (isLast ? "└── " : "├── ") + node.data);
	            printTreeHelper(node.left, prefix + (isLast ? "    " : "│   "), false);
	            printTreeHelper(node.right, prefix + (isLast ? "    " : "│   "), true);
	        }
	    }
	    
	    public void inOrderTraversal() {
	        System.out.print("In-order: ");
	        inOrderHelper(root);
	        System.out.println();
	    }
	    
	    private void inOrderHelper(BSTNode node) {
	        if (node != null) {
	            inOrderHelper(node.left);
	            System.out.print(node.data + " ");
	            inOrderHelper(node.right);
	        }
	    }
	}

