package graphs;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import nodes.Node;

public class Graph <T> {
    private Map<Node<T>, List<Node<T>>> mapa;

   public Graph() {
       this.mapa = new HashMap<Node<T>, List<Node<T>>>();
        
    }

    public void addNode(Node<T> node) {
        mapa.putIfAbsent(node, new ArrayList<Node<T>>());
        //mapa {N1: [], N2: []}
    }

    public void addEdge(Node<T> n1, Node<T> n2) {
        addNode(n1);
        addNode(n2);
        mapa.get(n1).add(n2);
        mapa.get(n2).add(n1);
       
    }

    public void printGraph(){
        for(Map.Entry<Node<T>, List<Node<T>>> entry : mapa.entrySet()){
            System.out.print(entry.getKey() + " -> ");
            for(Node<T> neighbor : entry.getValue()){
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    public Node<T>[] getNeighbors (Node<T> node){
        List<Node<T>> neighbors = mapa.get(node);
        if(neighbors == null){
            return null;
        }
        Node<T>[] neighborsArray = (Node<T>[]) Array.newInstance(Node.class, neighbors.size());
        return neighbors.toArray(neighborsArray);
    }

    
}
