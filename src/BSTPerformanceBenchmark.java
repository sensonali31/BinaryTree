import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;



public class BSTPerformanceBenchmark {
    // ========== BENCHMARK 1: Building Balanced Tree ==========
    public static void benchmarkBalancedTreeCreation(int size) {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║  BENCHMARK 1: BALANCED TREE CREATION              ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        
        // Generate data
        List<Integer> data = new ArrayList<>();
        for (int i = 1; i <= size; i++) {
            data.add(i);
        }
        
        // Shuffle for random insertion order
        Collections.shuffle(data);
        
        System.out.println("\nInserting " + size + " values in RANDOM order...");
        System.out.println("First 10 values: " + data.subList(0, 10));
        
        // Build tree and measure time
        BinarySearchTreeM2V2 balancedTree = new BinarySearchTreeM2V2();
        
        long startTime = System.nanoTime();
        
        for (int value : data) {
            balancedTree.insert(value);
        }
        
        long endTime = System.nanoTime();
        long insertionTime = endTime - startTime;
        
        // Display results
        int treeHeight = balancedTree.height();
        int nodeCount = balancedTree.countNodes();
        
        System.out.println("\n--- Results ---");
        System.out.println("Total nodes: " + nodeCount);
        System.out.println("Tree height: " + treeHeight);
        System.out.println("Expected height (log₂n): ~" + (int)(Math.log(size) / Math.log(2)));
        System.out.println("Insertion time: " + (insertionTime / 1_000_000.0) + " ms");
        System.out.println("Average per insert: " + (insertionTime / size) + " ns");
        
        if (treeHeight <= 2 * Math.log(size) / Math.log(2)) {
            System.out.println(" Tree is reasonably balanced!");
        }
    }
    
    // ========== BENCHMARK 2: Building Skewed Tree ==========
    public static void benchmarkSkewedTreeCreation(int size) {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║  BENCHMARK 2: SKEWED TREE CREATION                ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        
        System.out.println("\nInserting " + size + " values in SEQUENTIAL order...");
        System.out.println("Sequence: 1, 2, 3, 4, 5, ..., " + size);
        
        // Build tree and measure time
        BinarySearchTreeM2V2 skewedTree = new BinarySearchTreeM2V2();
        
        long startTime = System.nanoTime();
        
        for (int i = 1; i <= size; i++) {
            skewedTree.insert(i);
        }
        
        long endTime = System.nanoTime();
        long insertionTime = endTime - startTime;
        
        // Display results
        int treeHeight = skewedTree.height();
        int nodeCount = skewedTree.countNodes();
        
        System.out.println("\n--- Results ---");
        System.out.println("Total nodes: " + nodeCount);
        System.out.println("Tree height: " + treeHeight);
        System.out.println("Expected height (balanced): ~" + (int)(Math.log(size) / Math.log(2)));
        System.out.println("Insertion time: " + (insertionTime / 1_000_000.0) + " ms");
        System.out.println("Average per insert: " + (insertionTime / size) + " ns");
        
        if (treeHeight == size) {
            System.out.println("Tree is completely skewed (degenerate)!");
        }
    }
    
    // ========== BENCHMARK 3: Search Performance Comparison ==========
    public static void benchmarkSearchPerformance(int treeSize, int searchCount) {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║  BENCHMARK 3: SEARCH PERFORMANCE COMPARISON       ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        
        // Build balanced tree
        System.out.println("\nBuilding balanced tree with " + treeSize + " nodes...");
        List<Integer> data = new ArrayList<>();
        for (int i = 1; i <= treeSize; i++) {
            data.add(i);
        }
        Collections.shuffle(data);
        
        BinarySearchTreeM2V2 balancedTree = new BinarySearchTreeM2V2();
        for (int value : data) {
            balancedTree.insert(value);
        }
        
        // Build skewed tree
        System.out.println("Building skewed tree with " + treeSize + " nodes...");
        BinarySearchTreeM2V2 skewedTree = new BinarySearchTreeM2V2();
        for (int i = 1; i <= treeSize; i++) {
            skewedTree.insert(i);
        }
        
        // Generate random search values
        Random random = new Random(42); // Fixed seed for reproducibility
        List<Integer> searchValues = new ArrayList<>();
        for (int i = 0; i < searchCount; i++) {
            searchValues.add(random.nextInt(treeSize) + 1);
        }
        
        System.out.println("\nPerforming " + searchCount + " searches in each tree...");
        System.out.println("Sample search values: " + searchValues.subList(0, Math.min(10, searchCount)));
        
        // Benchmark balanced tree searches
        long balancedStartTime = System.nanoTime();
        int balancedFound = 0;
        
        for (int value : searchValues) {
            if (balancedTree.search(value)) {
                balancedFound++;
            }
        }
        
        long balancedEndTime = System.nanoTime();
        long balancedSearchTime = balancedEndTime - balancedStartTime;
        
        // Benchmark skewed tree searches
        long skewedStartTime = System.nanoTime();
        int skewedFound = 0;
        
        for (int value : searchValues) {
            if (skewedTree.search(value)) {
                skewedFound++;
            }
        }
        
        long skewedEndTime = System.nanoTime();
        long skewedSearchTime = skewedEndTime - skewedStartTime;
        
        // Display results
        System.out.println("\n--- BALANCED TREE RESULTS ---");
        System.out.println("Tree height: " + balancedTree.height());
        System.out.println("Total search time: " + (balancedSearchTime / 1_000.0) + " μs");
        System.out.println("Average per search: " + (balancedSearchTime / searchCount / 1_000.0) + " μs");
        System.out.println("Values found: " + balancedFound + "/" + searchCount);
        
        System.out.println("\n--- SKEWED TREE RESULTS ---");
        System.out.println("Tree height: " + skewedTree.height());
        System.out.println("Total search time: " + (skewedSearchTime / 1_000.0) + " μs");
        System.out.println("Average per search: " + (skewedSearchTime / searchCount / 1_000.0) + " μs");
        System.out.println("Values found: " + skewedFound + "/" + searchCount);
        
        // Performance comparison
        double performanceRatio = (double) skewedSearchTime / balancedSearchTime;
        
        System.out.println("\n--- PERFORMANCE COMPARISON ---");
        System.out.println("Skewed tree is " + String.format("%.1f", performanceRatio) + "× SLOWER");
        System.out.println("Time difference: " + ((skewedSearchTime - balancedSearchTime) / 1_000.0) + " μs");
        
        if (performanceRatio > 100) {
            System.out.println(" CRITICAL: Performance degradation exceeds 100×!");
        } else if (performanceRatio > 10) {
            System.out.println(" WARNING: Significant performance degradation detected!");
        }
    }
    
    // ========== BENCHMARK 4: Scaling Analysis ==========
    public static void benchmarkScalingBehavior() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║  BENCHMARK 4: SCALING BEHAVIOR ANALYSIS           ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        
        int[] sizes = {100, 500, 1000, 5000, 10000};
        int searchesPerSize = 100;
        
        System.out.println("\nAnalyzing how search time scales with tree size...");
        System.out.println("Performing " + searchesPerSize + " searches for each size\n");
        
        System.out.printf("%-10s %-15s %-15s %-20s %-15s%n", 
                         "Size", "Bal Height", "Skew Height", "Bal Avg (μs)", "Skew Avg (μs)");
        System.out.println("─".repeat(80));
        
        for (int size : sizes) {
            // Build balanced tree
            List<Integer> data = new ArrayList<>();
            for (int i = 1; i <= size; i++) {
                data.add(i);
            }
            Collections.shuffle(data);
            
            BinarySearchTreeM2V2 balancedTree = new BinarySearchTreeM2V2();
            for (int value : data) {
                balancedTree.insert(value);
            }
            
            // Build skewed tree
            BinarySearchTreeM2V2 skewedTree = new BinarySearchTreeM2V2();
            for (int i = 1; i <= size; i++) {
                skewedTree.insert(i);
            }
            
            // Generate search values
            Random random = new Random(42);
            List<Integer> searchValues = new ArrayList<>();
            for (int i = 0; i < searchesPerSize; i++) {
                searchValues.add(random.nextInt(size) + 1);
            }
            
            // Benchmark balanced searches
            long balancedStart = System.nanoTime();
            for (int value : searchValues) {
                balancedTree.search(value);
            }
            long balancedTime = System.nanoTime() - balancedStart;
            
            // Benchmark skewed searches
            long skewedStart = System.nanoTime();
            for (int value : searchValues) {
                skewedTree.search(value);
            }
            long skewedTime = System.nanoTime() - skewedStart;
            
            // Display results
            System.out.printf("%-10d %-15d %-15d %-20.2f %-15.2f%n",
                             size,
                             balancedTree.height(),
                             skewedTree.height(),
                             balancedTime / searchesPerSize / 1000.0,
                             skewedTime / searchesPerSize / 1000.0);
        }
        
        System.out.println("\n Notice: Balanced tree height grows logarithmically");
        System.out.println(" Notice: Skewed tree height grows linearly");
        System.out.println(" Notice: Search time follows the same pattern");
    }
    
    // ========== MAIN METHOD ==========
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║     BST PERFORMANCE BENCHMARK SUITE                ║");
        System.out.println("║     Demonstrating O(log n) vs O(n) Complexity      ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        
        // Configuration
        final int TREE_SIZE = 10000;
        final int SEARCH_COUNT = 1000;
        
        // Run benchmarks
        benchmarkBalancedTreeCreation(TREE_SIZE);
        
        benchmarkSkewedTreeCreation(TREE_SIZE);
        
        benchmarkSearchPerformance(TREE_SIZE, SEARCH_COUNT);
        
        benchmarkScalingBehavior();
        
    }
}

