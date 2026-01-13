class BinarySearchTree {
    Node root;
    public BinarySearchTree() {
        this.root = null;
    }
    
    // ========== RECURSIVE INSERTION ==========
    
    public void insertRecursive(int value) {
        System.out.println("\n--- Inserting " + value + " (Recursive) ---");
        root = insertRecursiveHelper(root, value, "root");
    }
    
    private Node insertRecursiveHelper(Node node, int value, String position) {
        // Base case: empty spot found - create new node
        if (node == null) {
            System.out.println("Creating new node with value " + value + " at " + position);
            return new Node(value);
        }
        
        // Recursive case: traverse to correct position
        if (value < node.data) {
            System.out.println(value + " < " + node.data + ", going LEFT");
            node.left = insertRecursiveHelper(node.left, value, "left of " + node.data);
        } else if (value > node.data) {
            System.out.println(value + " > " + node.data + ", going RIGHT");
            node.right = insertRecursiveHelper(node.right, value, "right of " + node.data);
        } else {
            System.out.println("Duplicate value " + value + " ignored");
        }
        
        return node;
    }
    
    // ========== ITERATIVE INSERTION ==========
    
    public void insertIterative(int value) {
        System.out.println("\n--- Inserting " + value + " (Iterative) ---");
        Node newNode = new Node(value);
        
        // Edge case: empty tree
        if (root == null) {
            root = newNode;
            System.out.println("Tree was empty, " + value + " becomes root");
            return;
        }
        
        Node current = root;
        Node parent = null;
        
        // Traverse to find insertion position
        while (current != null) {
            parent = current;
            
            if (value < current.data) {
                System.out.println(value + " < " + current.data + ", moving LEFT");
                current = current.left;
            } else if (value > current.data) {
                System.out.println(value + " > " + current.data + ", moving RIGHT");
                current = current.right;
            } else {
                System.out.println("Duplicate value " + value + " ignored");
                return;
            }
        }
        
        // Attach new node to parent
        if (value < parent.data) {
            parent.left = newNode;
            System.out.println("Attached " + value + " as LEFT child of " + parent.data);
        } else {
            parent.right = newNode;
            System.out.println("Attached " + value + " as RIGHT child of " + parent.data);
        }
    }
    
    // ========== HELPER METHODS ==========
    
    // In-order traversal (prints sorted values)
    public void inorderTraversal(Node node) {
        if (node != null) {
            inorderTraversal(node.left);
            System.out.print(node.data + " ");
            inorderTraversal(node.right);
        }
    }
    
    // Visual tree representation
    public void printTree(Node node, String prefix, boolean isLeft) {
        if (node != null) {
            System.out.println(prefix + (isLeft ? "├── " : "└── ") + node.data);
            if (node.left != null || node.right != null) {
                if (node.left != null) {
                    printTree(node.left, prefix + (isLeft ? "│   " : "    "), true);
                }
                if (node.right != null) {
                    printTree(node.right, prefix + (isLeft ? "│   " : "    "), false);
                }
            }
        }
    }
    
    // Calculate tree height
    public int height(Node node) {
        if (node == null) return 0;
        return Math.max(height(node.left), height(node.right)) + 1;
    }
    
    // Count total nodes
    public int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }
    
    // ========== DEMONSTRATION METHODS ==========
    
    public static void demonstrateRecursive() {
        System.out.println("========================================");
        System.out.println("RECURSIVE INSERTION DEMONSTRATION");
        System.out.println("========================================");
        
        BinarySearchTree bst = new BinarySearchTree();
        
        // Build balanced tree
        bst.insertRecursive(50);
        bst.insertRecursive(30);
        bst.insertRecursive(70);
        bst.insertRecursive(20);
        bst.insertRecursive(40);
        bst.insertRecursive(60);
        bst.insertRecursive(80);
        
        System.out.println("\n--- Final Tree Structure ---");
        bst.printTree(bst.root, "", false);
        
        System.out.print("\nIn-order Traversal: ");
        bst.inorderTraversal(bst.root);
        System.out.println("\nTree Height: " + bst.height(bst.root));
        System.out.println("Total Nodes: " + bst.countNodes(bst.root));
    }
    
    public static void demonstrateIterative() {
        System.out.println("\n\n========================================");
        System.out.println("ITERATIVE INSERTION DEMONSTRATION");
        System.out.println("========================================");
        
        BinarySearchTree bst = new BinarySearchTree();
        
        // Build same balanced tree
        bst.insertIterative(50);
        bst.insertIterative(30);
        bst.insertIterative(70);
        bst.insertIterative(20);
        bst.insertIterative(40);
        bst.insertIterative(60);
        bst.insertIterative(80);
        
        System.out.println("\n--- Final Tree Structure ---");
        bst.printTree(bst.root, "", false);
        
        System.out.print("\nIn-order Traversal: ");
        bst.inorderTraversal(bst.root);
        System.out.println("\nTree Height: " + bst.height(bst.root));
        System.out.println("Total Nodes: " + bst.countNodes(bst.root));
    }
    
    public static void demonstrateDegenerateTree() {
        System.out.println("\n\n========================================");
        System.out.println("DEGENERATE TREE (Sequential Insertion)");
        System.out.println("========================================");
        
        BinarySearchTree bst = new BinarySearchTree();
        
        System.out.println("Inserting sequential values: 10, 20, 30, 40, 50");
        bst.insertIterative(10);
        bst.insertIterative(20);
        bst.insertIterative(30);
        bst.insertIterative(40);
        bst.insertIterative(50);
        
        System.out.println("\n--- Final Tree Structure ---");
        bst.printTree(bst.root, "", false);
        
        System.out.print("\nIn-order Traversal: ");
        bst.inorderTraversal(bst.root);
        System.out.println("\nTree Height: " + bst.height(bst.root));
        System.out.println("Total Nodes: " + bst.countNodes(bst.root));
        System.out.println("\n WARNING: Height equals node count - this is a degenerate tree!");
        System.out.println("Search time degraded from O(log n) to O(n)");
    }
    
    public static void comparePerformance() {
        System.out.println("\n\n========================================");
        System.out.println("PERFORMANCE COMPARISON");
        System.out.println("========================================");
        
        int[] testData = {50, 25, 75, 12, 37, 62, 87, 6, 18, 31, 43, 56, 68, 81, 93};
        
        // Test recursive
        BinarySearchTree bst1 = new BinarySearchTree();
        long startTime = System.nanoTime();
        for (int value : testData) {
            bst1.insertRecursive(value);
        }
        long recursiveTime = System.nanoTime() - startTime;
        
        // Test iterative
        BinarySearchTree bst2 = new BinarySearchTree();
        startTime = System.nanoTime();
        for (int value : testData) {
            bst2.insertIterative(value);
        }
        long iterativeTime = System.nanoTime() - startTime;
        
        System.out.println("\nInserting " + testData.length + " values:");
        System.out.println("Recursive time: " + recursiveTime + " nanoseconds");
        System.out.println("Iterative time: " + iterativeTime + " nanoseconds");
        System.out.println("\nBoth produce identical trees with height: " + bst1.height(bst1.root));
    }
    
    // ========== MAIN METHOD ==========
    
    public static void main(String[] args) {
        demonstrateRecursive();
        demonstrateIterative();
        demonstrateDegenerateTree();
        comparePerformance();
    }
}
