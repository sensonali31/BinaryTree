public class StandardBST {
    private class Node {
        int data;
        Node left, right;
        
        Node(int data) {
            this.data = data;
        }
    }
    
    private Node root;
    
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
    
    public int getHeight() {
        return heightHelper(root);
    }
    
    private int heightHelper(Node node) {
        if (node == null) return 0;
        return Math.max(heightHelper(node.left), heightHelper(node.right)) + 1;
    }
}
