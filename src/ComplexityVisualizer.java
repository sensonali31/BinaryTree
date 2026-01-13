import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
	
public class ComplexityVisualizer {

	    // ========== DEMO 1: Insertion Order Impact ==========
	    public static void demonstrateInsertionOrderImpact() {
	        System.out.println("\n╔════════════════════════════════════════════════════╗");
	        System.out.println("║  DEMO 1: INSERTION ORDER IMPACT                   ║");
	        System.out.println("╚════════════════════════════════════════════════════╝");
	        
	        int[] randomOrder = {50, 30, 70, 20, 40, 60, 80};
	        int[] sequentialOrder = {10, 20, 30, 40, 50, 60, 70};
	        
	        // Scenario A: Random Insertion
	        System.out.println("\n--- SCENARIO A: Random Insertion Order ---");
	        System.out.println("Inserting: 50, 30, 70, 20, 40, 60, 80\n");
	        
	        BinarySearchTreeM2V3 randomTree = new BinarySearchTreeM2V3();
	        for (int i = 0; i < randomOrder.length; i++) {
	            randomTree.insert(randomOrder[i]);
	            System.out.println("After inserting " + randomOrder[i] + 
	                             " → Height: " + randomTree.height() + 
	                             ", Nodes: " + randomTree.countNodes());
	        }
	        
	        System.out.println("\n✓ Result: Balanced tree");
	        System.out.println("  Final Height: " + randomTree.height());
	        System.out.println("  Total Nodes: " + randomTree.countNodes());
	        System.out.println("  Avg Path Length: " + String.format("%.1f", randomTree.averageDepth()));
	        System.out.println("  Expected Comparisons: ~" + 
	                          (int)(Math.log(randomTree.countNodes()) / Math.log(2)) + " per search");
	        System.out.println("\n→ Now view this on VisuAlgo.net to see the balanced structure");
	        
	        // Scenario B: Sequential Insertion
	        System.out.println("\n\n--- SCENARIO B: Sequential Insertion Order ---");
	        System.out.println("Inserting: 10, 20, 30, 40, 50, 60, 70\n");
	        
	        BinarySearchTreeM2V3 sequentialTree = new BinarySearchTreeM2V3();
	        for (int i = 0; i < sequentialOrder.length; i++) {
	            sequentialTree.insert(sequentialOrder[i]);
	            System.out.println("After inserting " + sequentialOrder[i] + 
	                             " → Height: " + sequentialTree.height() + 
	                             ", Nodes: " + sequentialTree.countNodes());
	        }
	        
	        System.out.println("\n⚠ Result: Right-skewed chain");
	        System.out.println("  Final Height: " + sequentialTree.height());
	        System.out.println("  Total Nodes: " + sequentialTree.countNodes());
	        System.out.println("  Avg Path Length: " + String.format("%.1f", sequentialTree.averageDepth()));
	        System.out.println("  Max Comparisons: " + sequentialTree.countNodes() + " per search");
	        System.out.println("\n→ Now view this on VisuAlgo.net to see the skewed chain");
	        
	        // Comparison
	        System.out.println("\n--- COMPARISON METRICS ---");
	        System.out.println("Random insertion → Height: " + randomTree.height() + " (balanced)");
	        System.out.println("Sequential insertion → Height: " + sequentialTree.height() + " (skewed)");
	        System.out.println("Height ratio: " + 
	                          String.format("%.1f", (double)sequentialTree.height() / randomTree.height()) + "×");
	        System.out.println("Path length ratio: " + 
	                          String.format("%.1f", sequentialTree.averageDepth() / randomTree.averageDepth()) + "×");
	    }
	    
	    // ========== DEMO 2: Search Path Comparison ==========
	    public static void demonstrateSearchPaths() {
	        System.out.println("\n╔════════════════════════════════════════════════════╗");
	        System.out.println("║  DEMO 2: SEARCH PATH LENGTH COMPARISON            ║");
	        System.out.println("╚════════════════════════════════════════════════════╝");
	        
	        // Build balanced tree
	        System.out.println("\n--- Balanced Tree Search Analysis ---");
	        BinarySearchTreeM2V3 balanced = new BinarySearchTreeM2V3();
	        int[] balancedData = {50, 30, 70, 20, 40, 60, 80};
	        System.out.println("Built with: 50, 30, 70, 20, 40, 60, 80");
	        
	        for (int val : balancedData) {
	            balanced.insert(val);
	        }
	        
	        System.out.println("\nSearch path lengths:");
	        int[] searchValues = {20, 40, 60, 80};
	        int totalPathBalanced = 0;
	        
	        for (int target : searchValues) {
	            int pathLength = balanced.searchWithPathLength(target);
	            System.out.println("  Search for " + target + ": " + pathLength + " comparisons");
	            totalPathBalanced += pathLength;
	        }
	        
	        System.out.println("\nAverage path length: " + 
	                          String.format("%.1f", (double)totalPathBalanced / searchValues.length));
	        System.out.println("Tree average depth: " + String.format("%.1f", balanced.averageDepth()));
	        System.out.println("\n→ View on VisuAlgo.net: Watch short, branching search paths");
	        
	        // Build skewed tree
	        System.out.println("\n\n--- Skewed Tree Search Analysis ---");
	        BinarySearchTreeM2V3 skewed = new BinarySearchTreeM2V3();
	        int[] skewedData = {10, 20, 30, 40, 50, 60, 70};
	        System.out.println("Built with: 10, 20, 30, 40, 50, 60, 70");
	        
	        for (int val : skewedData) {
	            skewed.insert(val);
	        }
	        
	        System.out.println("\nSearch path lengths:");
	        int[] skewedSearchValues = {20, 40, 60, 70};
	        int totalPathSkewed = 0;
	        
	        for (int target : skewedSearchValues) {
	            int pathLength = skewed.searchWithPathLength(target);
	            System.out.println("  Search for " + target + ": " + pathLength + " comparisons");
	            totalPathSkewed += pathLength;
	        }
	        
	        System.out.println("\nAverage path length: " + 
	                          String.format("%.1f", (double)totalPathSkewed / skewedSearchValues.length));
	        System.out.println("Tree average depth: " + String.format("%.1f", skewed.averageDepth()));
	        System.out.println("\n→ View on VisuAlgo.net: Watch long, linear search paths");
	        
	        // Comparison
	        System.out.println("\n--- PATH LENGTH COMPARISON ---");
	        System.out.println("Balanced tree: avg " + 
	                          String.format("%.1f", (double)totalPathBalanced / searchValues.length) + 
	                          " comparisons");
	        System.out.println("Skewed tree: avg " + 
	                          String.format("%.1f", (double)totalPathSkewed / skewedSearchValues.length) + 
	                          " comparisons");
	        System.out.println("Difference: " + 
	                          String.format("%.1f", 
	                          (double)totalPathSkewed / totalPathBalanced) + "× more comparisons in skewed tree");
	    }
	    
	    // ========== DEMO 3: Height Growth Patterns ==========
	    public static void demonstrateHeightGrowth() {
	        System.out.println("\n╔════════════════════════════════════════════════════╗");
	        System.out.println("║  DEMO 3: HEIGHT GROWTH PATTERNS                   ║");
	        System.out.println("╚════════════════════════════════════════════════════╝");
	        
	        System.out.println("\nObserving height growth as trees expand...\n");
	        
	        int[] sizes = {10, 20, 50, 100, 200, 500, 1000};
	        
	        System.out.printf("%-10s %-18s %-18s %-18s %-15s%n", 
	                         "Size", "Balanced Height", "Skewed Height", "Theoretical log₂(n)", "Growth Ratio");
	        System.out.println("─".repeat(85));
	        
	        for (int size : sizes) {
	            // Build balanced tree
	            List<Integer> data = new ArrayList<>();
	            for (int i = 1; i <= size; i++) {
	                data.add(i);
	            }
	            Collections.shuffle(data);
	            
	            BinarySearchTreeM2V3 balanced = new BinarySearchTreeM2V3();
	            for (int value : data) {
	                balanced.insert(value);
	            }
	            
	            // Build skewed tree
	            BinarySearchTreeM2V3 skewed = new BinarySearchTreeM2V3();
	            for (int i = 1; i <= size; i++) {
	                skewed.insert(i);
	            }
	            
	            int balancedHeight = balanced.height();
	            int skewedHeight = skewed.height();
	            int theoretical = (int)(Math.log(size) / Math.log(2));
	            double ratio = (double)skewedHeight / balancedHeight;
	            
	            System.out.printf("%-10d %-18d %-18d %-18d %-15.1f×%n",
	                             size, balancedHeight, skewedHeight, theoretical, ratio);
	        }
	        
	        System.out.println("\n✓ Observation: Balanced height ≈ log₂(n) - logarithmic growth");
	        System.out.println("✓ Observation: Skewed height = n - linear growth");
	        System.out.println("✓ Observation: Growth ratio increases with size");
	        System.out.println("\n→ Visualize this on VisuAlgo.net by building trees of different sizes");
	    }
	    
	    // ========== DEMO 4: Real-Time Metrics During Construction ==========
	    public static void demonstrateRealTimeMetrics() {
	        System.out.println("\n╔════════════════════════════════════════════════════╗");
	        System.out.println("║  DEMO 4: REAL-TIME CONSTRUCTION METRICS           ║");
	        System.out.println("╚════════════════════════════════════════════════════╝");
	        
	        System.out.println("\n--- Building Tree Step-by-Step ---");
	        System.out.println("Insertion sequence: 50, 25, 75, 12, 37, 62, 87\n");
	        
	        BinarySearchTreeM2V3 tree = new BinarySearchTreeM2V3();
	        int[] sequence = {50, 25, 75, 12, 37, 62, 87};
	        
	        System.out.printf("%-10s %-10s %-10s %-15s %-15s%n", 
	                         "Step", "Value", "Height", "Nodes", "Avg Depth");
	        System.out.println("─".repeat(65));
	        
	        for (int i = 0; i < sequence.length; i++) {
	            tree.insert(sequence[i]);
	            
	            System.out.printf("%-10d %-10d %-10d %-15d %-15.1f%n",
	                             i + 1,
	                             sequence[i],
	                             tree.height(),
	                             tree.countNodes(),
	                             tree.averageDepth());
	        }
	        
	        int theoretical = (int)(Math.log(tree.countNodes()) / Math.log(2));
	        
	        System.out.println("\n Final Metrics:");
	        System.out.println("  Height: " + tree.height() + " (theoretical minimum: " + theoretical + ")");
	        System.out.println("  Nodes: " + tree.countNodes());
	        System.out.println("  Average depth: " + String.format("%.1f", tree.averageDepth()));
	        
	    }
	    
	    
	    // ========== MAIN METHOD ==========
	    public static void main(String[] args) {
	        System.out.println("╔════════════════════════════════════════════════════╗");
	        System.out.println("║  BST COMPLEXITY VISUALIZATION DEMONSTRATIONS       ║");
	        System.out.println("║  Video 3: Making Complexity Visible              ║");
	        System.out.println("╚════════════════════════════════════════════════════╝");
	        
	        System.out.println("\nThese demonstrations provide metrics to verify on VisuAlgo.net");
	        System.out.println("Use the website to see the actual tree structures!");
	        
	        // Run demonstrations
	        demonstrateInsertionOrderImpact();
	        
	        demonstrateSearchPaths();
	        
	        demonstrateHeightGrowth();
	        
	        demonstrateRealTimeMetrics();
	        
	     
	      
	    }
	}
