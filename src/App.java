import trees.intTree;

public class App {
    public static void main(String[] args) throws Exception {
        runIntTree();
    }

    private static void runIntTree() {
        intTree tree = new intTree();
        tree.insert(10);
        tree.insert(5);
        tree.insert(3);
        tree.insert(15);

        System.out.println("Pre-order");
        tree.preOrder();
        System.out.println("\nPost-order");
        tree.posOrder();
        System.out.println("\nIn-order");
        tree.inOrder();
        System.out.println("\nSize: " + tree.size());
    }
}
