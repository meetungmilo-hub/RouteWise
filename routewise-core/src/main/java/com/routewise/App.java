
package com.routewise;

import com.routewise.graph.Graph;
import com.routewise.model.Edge;
import com.routewise.model.Node;

public class App {

    public static void main(String[] args) {

        Node a = new Node("A");
        Node b = new Node("B");
        Node c = new Node("C");
        Node d = new Node("D");

        Graph graph = new Graph();

        graph.addBidirectionalEdge(a, b, 4);
        graph.addBidirectionalEdge(a, c, 2);
        graph.addBidirectionalEdge(b, c, 1);
        graph.addBidirectionalEdge(b, d, 3);
        graph.addBidirectionalEdge(c, d, 8);

        System.out.println("Nodes: " + graph.nodeCount());
        System.out.println("Edges: " + graph.edgeCount());

        for (Node node : graph.getNodes()) {

            System.out.print(node.id() + " -> ");

            for (Edge edge : graph.getNeighbors(node)) {
                System.out.print(
                    edge.to().id() +
                    "(" + edge.distanceKm() + " km) "
                );
            }

            System.out.println();
        }
    }
}
