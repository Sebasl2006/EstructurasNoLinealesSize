import graphs.Graph;
import nodes.Node;
import trees.intTree;

public class App {
    public static void main(String[] args) throws Exception {
        runIntTree();
        runGraph();
    }

    private static void runIntTree() {
        intTree tree = new intTree();
        tree.insert(10);
        tree.insert(5);
        tree.insert(3);
        tree.insert(15);

    //     System.out.println("Pre-order");
    //     tree.preOrder();
    //     System.out.println("\nPost-order");
    //     tree.posOrder();
    //     System.out.println("\nIn-order");
    //     tree.inOrder();
    //     System.out.println("\nSize: " + tree.size());
     }


     private static void runGraph(){
        Graph<String> graph = new Graph<>();

        Node<String> nA = new Node<>("A");
        Node<String> nB = new Node<>("B");
        Node<String> nC = new Node<>("C" );
        Node<String> nD = new Node<>("D");
        graph.addEdge(nA, nB);
        graph.addEdge(nA, nC);
        graph.addEdge(nB, nD);
        graph.addEdge(nC, nD);
        graph.printGraph();


        Node<String>[] neighbors = graph.getNeighbors(nA);
        System.out.print("Neighbors de A: ");
        for (Node<String> neighbor : neighbors) {
            System.out.print(neighbor + " ");
        }
        System.out.println();

        
     }
}
