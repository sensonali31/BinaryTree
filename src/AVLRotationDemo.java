
public class AVLRotationDemo {	    
	    public static void main(String[] args) {
	        System.out.println("╔════════════════════════════════════════════════════════╗");
	        System.out.println("║  MODULE 3 VIDEO 2: IMPLEMENTING ROTATIONS IN JAVA     ║");
	        System.out.println("╚════════════════════════════════════════════════════════╝");
	        
	        // Run all demonstrations
	        demo1_SingleRightRotation();
	        demo2_SingleLeftRotation();
	        demo3_LeftRightDoubleRotation();
	        demo4_RightLeftDoubleRotation();
	        demo5_ComprehensiveInsertion();
	        demo6_CompareWithStandardBST();
	        
	        System.out.println("\n╔════════════════════════════════════════════════════════╗");
	        System.out.println("║  ALL DEMONSTRATIONS COMPLETE                          ║");
	        System.out.println("╚════════════════════════════════════════════════════════╝");
	    }
	    
	    // ========== DEMO 1: Single Right Rotation (Left-Left Case) ==========
	    public static void demo1_SingleRightRotation() {
	        System.out.println("\n" + "═".repeat(60));
	        System.out.println("DEMO 1: SINGLE RIGHT ROTATION (Left-Left Case)");
	        System.out.println("═".repeat(60));
	        System.out.println("Insertion sequence: 30, 20, 10");
	        System.out.println("This creates a left-left imbalance at node 30");
	        
	        AVLTree tree = new AVLTree();
	        tree.insert(30);
	        tree.insert(20);
	        tree.insert(10);  // This triggers right rotation
	        
	        tree.printTree();
	        tree.inOrderTraversal();
	        
	        System.out.println("\n✓ Result: Node 20 becomes new root");
	        System.out.println("✓ Balanced tree with height " + tree.getTreeHeight());
	    }
	    
	    // ========== DEMO 2: Single Left Rotation (Right-Right Case) ==========
	    public static void demo2_SingleLeftRotation() {
	        System.out.println("\n" + "═".repeat(60));
	        System.out.println("DEMO 2: SINGLE LEFT ROTATION (Right-Right Case)");
	        System.out.println("═".repeat(60));
	        System.out.println("Insertion sequence: 10, 20, 30");
	        System.out.println("This creates a right-right imbalance at node 10");
	        
	        AVLTree tree = new AVLTree();
	        tree.insert(10);
	        tree.insert(20);
	        tree.insert(30);  // This triggers left rotation
	        
	        tree.printTree();
	        tree.inOrderTraversal();
	        
	        System.out.println("\n✓ Result: Node 20 becomes new root");
	        System.out.println("✓ Balanced tree with height " + tree.getTreeHeight());
	    }
	    
	    // ========== DEMO 3: Left-Right Double Rotation ==========
	    public static void demo3_LeftRightDoubleRotation() {
	        System.out.println("\n" + "═".repeat(60));
	        System.out.println("DEMO 3: LEFT-RIGHT DOUBLE ROTATION (Zigzag Case)");
	        System.out.println("═".repeat(60));
	        System.out.println("Insertion sequence: 30, 10, 20");
	        System.out.println("This creates a left-right zigzag imbalance at node 30");
	        
	        AVLTree tree = new AVLTree();
	        tree.insert(30);
	        tree.insert(10);
	        tree.insert(20);  // This triggers left-right double rotation
	        
	        tree.printTree();
	        tree.inOrderTraversal();
	        
	        System.out.println("\n✓ Result: Node 20 becomes new root");
	        System.out.println("✓ Zigzag straightened, tree balanced with height " + tree.getTreeHeight());
	    }
	    
	    // ========== DEMO 4: Right-Left Double Rotation ==========
	    public static void demo4_RightLeftDoubleRotation() {
	        System.out.println("\n" + "═".repeat(60));
	        System.out.println("DEMO 4: RIGHT-LEFT DOUBLE ROTATION (Zigzag Case)");
	        System.out.println("═".repeat(60));
	        System.out.println("Insertion sequence: 10, 30, 20");
	        System.out.println("This creates a right-left zigzag imbalance at node 10");
	        
	        AVLTree tree = new AVLTree();
	        tree.insert(10);
	        tree.insert(30);
	        tree.insert(20);  // This triggers right-left double rotation
	        
	        tree.printTree();
	        tree.inOrderTraversal();
	        
	        System.out.println("\n✓ Result: Node 20 becomes new root");
	        System.out.println("✓ Zigzag straightened, tree balanced with height " + tree.getTreeHeight());
	    }
	    
	    // ========== DEMO 5: Comprehensive Insertion Sequence ==========
	    public static void demo5_ComprehensiveInsertion() {
	        System.out.println("\n" + "═".repeat(60));
	        System.out.println("DEMO 5: COMPREHENSIVE INSERTION SEQUENCE");
	        System.out.println("═".repeat(60));
	        System.out.println("Insertion sequence: 50, 25, 75, 10, 30, 60, 80, 5, 15");
	        System.out.println("This demonstrates multiple rotations during tree construction");
	        
	        AVLTree tree = new AVLTree();
	        int[] values = {50, 25, 75, 10, 30, 60, 80, 5, 15};
	        
	        for (int value : values) {
	            tree.insert(value);
	        }
	        
	        tree.printTree();
	        tree.inOrderTraversal();
	        
	        System.out.println("\n✓ Final tree height: " + tree.getTreeHeight());
	        System.out.println("✓ Theoretical minimum height for 9 nodes: " + 
	                          (int)(Math.log(9) / Math.log(2) + 1));
	        System.out.println("✓ Tree remains balanced throughout all insertions");
	    }
	    
	    // ========== DEMO 6: Compare AVL with Standard BST ==========
	    public static void demo6_CompareWithStandardBST() {
	        System.out.println("\n" + "═".repeat(60));
	        System.out.println("DEMO 6: AVL TREE VS STANDARD BST COMPARISON");
	        System.out.println("═".repeat(60));
	        System.out.println("Inserting sequential values: 1, 2, 3, 4, 5, 6, 7");
	        System.out.println("This is the worst case for standard BST");
	        
	        // AVL Tree
	        AVLTree avlTree = new AVLTree();
	        StandardBST standardBST = new StandardBST();
	        
	        int[] sequentialValues = {1, 2, 3, 4, 5, 6, 7};
	        
	        System.out.println("\n--- AVL Tree Insertions ---");
	        for (int value : sequentialValues) {
	            avlTree.insert(value);
	        }
	        
	        System.out.println("\n--- Standard BST Insertions (no output - creates chain) ---");
	        for (int value : sequentialValues) {
	            standardBST.insert(value);
	        }
	        
	        System.out.println("\n--- Final AVL Tree Structure ---");
	        avlTree.printTree();
	        avlTree.inOrderTraversal();
	        
	        System.out.println("\n--- Performance Comparison ---");
	        System.out.println("AVL Tree Height: " + avlTree.getTreeHeight());
	        System.out.println("Standard BST Height: " + standardBST.getHeight());
	        System.out.println("Height Ratio: " + 
	                          String.format("%.1f", (double)standardBST.getHeight() / avlTree.getTreeHeight()) + "×");
	        
	        System.out.println("\n AVL maintains O(log n) height: " + avlTree.getTreeHeight());
	        System.out.println(" Standard BST degrades to O(n) height: " + standardBST.getHeight());
	        System.out.println(" Search operations " + 
	                          String.format("%.1f", (double)standardBST.getHeight() / avlTree.getTreeHeight()) + 
	                          " faster in AVL tree");
	    }
}

