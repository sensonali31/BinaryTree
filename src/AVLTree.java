
public class AVLTree {
    AVLNode root;
    
    // ========== UTILITY METHODS ==========
    
    // Get height of a node (handles null)
    private int height(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }
    
    // Calculate balance factor: left height - right height
    private int getBalanceFactor(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return height(node.left) - height(node.right);
    }
    
    // Update height of a node based on children
    private void updateHeight(AVLNode node) {
        if (node != null) {
            node.height = Math.max(height(node.left), height(node.right)) + 1;
        }
    }
    
    // ========== ROTATION METHODS ==========
    
    /**
     * SINGLE RIGHT ROTATION (Left-Left Case)
     * 
     * Used when: Balance factor is +2 and left child's balance factor >= 0
     * 
     *      y                               x
     *     / \                            /   \
     *    x   T3   -- Right Rotate -->   T1    y
     *   / \                                  / \
     *  T1  T2                               T2  T3
     */
    private AVLNode rotateRight(AVLNode y) {
        System.out.println("  → Performing RIGHT rotation at node " + y.data);
        
        // Step 1: Save references
        AVLNode x = y.left;        // x will be the new root
        AVLNode T2 = x.right;      // Save middle subtree
        
        // Step 2: Perform rotation
        x.right = y;               // y becomes right child of x
        y.left = T2;               // Middle subtree becomes y's left child
        
        // Step 3: Update heights (order matters - update y first, then x)
        updateHeight(y);
        updateHeight(x);
        
        // Step 4: Return new root
        return x;
    }
    
    /**
     * SINGLE LEFT ROTATION (Right-Right Case)
     * 
     * Used when: Balance factor is -2 and right child's balance factor <= 0
     * 
     *    x                                y
     *   / \                             /   \
     *  T1  y    -- Left Rotate -->     x    T3
     *     / \                         / \
     *    T2  T3                      T1  T2
     */
    private AVLNode rotateLeft(AVLNode x) {
        System.out.println("  → Performing LEFT rotation at node " + x.data);
        
        // Step 1: Save references
        AVLNode y = x.right;       // y will be the new root
        AVLNode T2 = y.left;       // Save middle subtree
        
        // Step 2: Perform rotation
        y.left = x;                // x becomes left child of y
        x.right = T2;              // Middle subtree becomes x's right child
        
        // Step 3: Update heights (order matters - update x first, then y)
        updateHeight(x);
        updateHeight(y);
        
        // Step 4: Return new root
        return y;
    }
    
    /**
     * LEFT-RIGHT DOUBLE ROTATION (Left-Right Case)
     * 
     * Used when: Balance factor is +2 and left child's balance factor < 0
     * 
     * This is a zigzag case: left child's RIGHT subtree caused imbalance
     * Solution: First rotate left on left child, then rotate right on node
     */
    private AVLNode rotateLeftRight(AVLNode node) {
        System.out.println("  → Performing LEFT-RIGHT double rotation at node " + node.data);
        
        // Step 1: Rotate left on left child (straightens the zigzag)
        node.left = rotateLeft(node.left);
        
        // Step 2: Rotate right on node
        return rotateRight(node);
    }
    
    /**
     * RIGHT-LEFT DOUBLE ROTATION (Right-Left Case)
     * 
     * Used when: Balance factor is -2 and right child's balance factor > 0
     * 
     * This is a zigzag case: right child's LEFT subtree caused imbalance
     * Solution: First rotate right on right child, then rotate left on node
     */
    private AVLNode rotateRightLeft(AVLNode node) {
        System.out.println("  → Performing RIGHT-LEFT double rotation at node " + node.data);
        
        // Step 1: Rotate right on right child (straightens the zigzag)
        node.right = rotateRight(node.right);
        
        // Step 2: Rotate left on node
        return rotateLeft(node);
    }
    
    // ========== AVL INSERTION WITH AUTO-BALANCING ==========
    
    public void insert(int value) {
        System.out.println("\nInserting " + value + "...");
        root = insertHelper(root, value);
        System.out.println("  Tree height after insertion: " + height(root));
    }
    
    private AVLNode insertHelper(AVLNode node, int value) {
        // Step 1: Standard BST insertion
        if (node == null) {
            System.out.println("  Created new node with value " + value);
            return new AVLNode(value);
        }
        
        if (value < node.data) {
            node.left = insertHelper(node.left, value);
        } else if (value > node.data) {
            node.right = insertHelper(node.right, value);
        } else {
            // Duplicate values not allowed
            return node;
        }
        
        // Step 2: Update height of current node
        updateHeight(node);
        
        // Step 3: Get balance factor to check for imbalance
        int balance = getBalanceFactor(node);
        
        System.out.println("  At node " + node.data + ": balance factor = " + balance);
        
        // Step 4: Perform rotations if unbalanced
        
        // Left-Left Case (balance > 1 and value inserted in left subtree of left child)
        if (balance > 1 && value < node.left.data) {
            System.out.println("  Detected LEFT-LEFT case at node " + node.data);
            return rotateRight(node);
        }
        
        // Right-Right Case (balance < -1 and value inserted in right subtree of right child)
        if (balance < -1 && value > node.right.data) {
            System.out.println("  Detected RIGHT-RIGHT case at node " + node.data);
            return rotateLeft(node);
        }
        
        // Left-Right Case (balance > 1 and value inserted in right subtree of left child)
        if (balance > 1 && value > node.left.data) {
            System.out.println("  Detected LEFT-RIGHT case at node " + node.data);
            return rotateLeftRight(node);
        }
        
        // Right-Left Case (balance < -1 and value inserted in left subtree of right child)
        if (balance < -1 && value < node.right.data) {
            System.out.println("  Detected RIGHT-LEFT case at node " + node.data);
            return rotateRightLeft(node);
        }
        
        // No rotation needed
        return node;
    }
    
    // ========== TRAVERSAL AND DISPLAY METHODS ==========
    
    public void inOrderTraversal() {
        System.out.print("In-order traversal: ");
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
    
    public void printTree() {
        System.out.println("\nTree Structure:");
        printTreeHelper(root, "", true);
    }
    
    private void printTreeHelper(AVLNode node, String prefix, boolean isLast) {
        if (node != null) {
            System.out.println(prefix + (isLast ? "└── " : "├── ") + 
                             node.data + " (h=" + node.height + ", bf=" + getBalanceFactor(node) + ")");
            printTreeHelper(node.left, prefix + (isLast ? "    " : "│   "), false);
            printTreeHelper(node.right, prefix + (isLast ? "    " : "│   "), true);
        }
    }
    
    public int getTreeHeight() {
        return height(root);
    }
}
