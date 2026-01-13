
public class AVLTreeM3V2 {
	AVLNode root;
    private int comparisonCount;
    private int rotationCount;
    
    // Utility methods
    private int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }
    
    private int getBalanceFactor(AVLNode node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }
    
    private void updateHeight(AVLNode node) {
        if (node != null) {
            node.height = Math.max(height(node.left), height(node.right)) + 1;
        }
    }
    
    // Rotation methods
    private AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;
        
        x.right = y;
        y.left = T2;
        
        updateHeight(y);
        updateHeight(x);
        
        rotationCount++;
        return x;
    }
    
    private AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;
        
        y.left = x;
        x.right = T2;
        
        updateHeight(x);
        updateHeight(y);
        
        rotationCount++;
        return y;
    }
    
    // Insert with verbose output
    public void insert(int value) {
        root = insertHelper(root, value);
    }
    
    public void insertVerbose(int value) {
        System.out.println("  Inserting " + value + "...");
        int rotationsBefore = rotationCount;
        root = insertHelper(root, value);
        if (rotationCount > rotationsBefore) {
            System.out.println("    Rotations performed: " + (rotationCount - rotationsBefore));
        }
    }
    
    private AVLNode insertHelper(AVLNode node, int value) {
        if (node == null) {
            return new AVLNode(value);
        }
        
        if (value < node.data) {
            node.left = insertHelper(node.left, value);
        } else if (value > node.data) {
            node.right = insertHelper(node.right, value);
        } else {
            return node;
        }
        
        updateHeight(node);
        int balance = getBalanceFactor(node);
        
        // Left-Left Case
        if (balance > 1 && value < node.left.data) {
            return rotateRight(node);
        }
        
        // Right-Right Case
        if (balance < -1 && value > node.right.data) {
            return rotateLeft(node);
        }
        
        // Left-Right Case
        if (balance > 1 && value > node.left.data) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        
        // Right-Left Case
        if (balance < -1 && value < node.right.data) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        
        return node;
    }
    
    public boolean search(int value) {
        comparisonCount = 0;
        return searchHelper(root, value);
    }
    
    private boolean searchHelper(AVLNode node, int value) {
        if (node == null) return false;
        comparisonCount++;
        if (value == node.data) return true;
        if (value < node.data) return searchHelper(node.left, value);
        return searchHelper(node.right, value);
    }
    
    public int getLastComparisonCount() {
        return comparisonCount;
    }
    
    public int getRotationCount() {
        return rotationCount;
    }
    
    public void resetRotationCount() {
        rotationCount = 0;
    }
    
    public int getHeight() {
        return height(root);
    }
    
    public int countNodes() {
        return countHelper(root);
    }
    
    private int countHelper(AVLNode node) {
        if (node == null) return 0;
        return 1 + countHelper(node.left) + countHelper(node.right);
    }
    
    public double getAverageDepth() {
        int[] result = new int[2];
        averageDepthHelper(root, 1, result);
        return result[1] > 0 ? (double) result[0] / result[1] : 0;
    }
    
    private void averageDepthHelper(AVLNode node, int depth, int[] result) {
        if (node == null) return;
        result[0] += depth;
        result[1]++;
        averageDepthHelper(node.left, depth + 1, result);
        averageDepthHelper(node.right, depth + 1, result);
    }
    
    public void printTree() {
        System.out.println("AVL Tree Structure:");
        printTreeHelper(root, "", true);
    }
    
    private void printTreeHelper(AVLNode node, String prefix, boolean isLast) {
        if (node != null) {
            System.out.println(prefix + (isLast ? "└── " : "├── ") + 
                             node.data + " (bf=" + getBalanceFactor(node) + ")");
            printTreeHelper(node.left, prefix + (isLast ? "    " : "│   "), false);
            printTreeHelper(node.right, prefix + (isLast ? "    " : "│   "), true);
        }
    }
    
    public void inOrderTraversal() {
        System.out.print("In-order: ");
        inOrderHelper(root);
        System.out.println();
    }
    
    private void inOrderHelper(AVLNode node) {
        if (node != null) {
            inOrderHelper(node.left);
            System.out.print(node.data + " ");
            inOrderHelper(node.right);
        }
    }

}
