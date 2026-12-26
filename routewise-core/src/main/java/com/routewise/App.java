package com.routewise;

import com.routewise.algorithm.*;
import com.routewise.cost.*;
import com.routewise.graph.Graph;
import com.routewise.model.*;

public class App {

    public static void main(String[] args) {

        Node a = new Node("A");
        Node b = new Node("B");
        Node c = new Node("C");
        Node d = new Node("D");
        Node e = new Node("E");

        Graph graph = new Graph();

        // City road
        graph.addEdge(a, b, 9, 30, 0);
        graph.addEdge(b, d, 9, 30, 0);

        // Highway
        graph.addEdge(a, c, 12, 80, 40);
        graph.addEdge(c, d, 12, 80, 0);

        // Alternative road
        graph.addEdge(a, e, 10, 45, 0);
        graph.addEdge(e, d, 11, 45, 0);

        VehicleProfile car = new VehicleProfile(
            15, 35, 1.5, 100, 2.31
        );

        PathFinder finder = new Dijkstra();

        compare("SHORTEST", finder, graph, a, d,
            CostFunctions.shortest(), car);

        compare("FASTEST", finder, graph, a, d,
            CostFunctions.fastest(), car);

        compare("CHEAPEST", finder, graph, a, d,
            CostFunctions.cheapest(car), car);

        compare("BALANCED", finder, graph, a, d,
            CostFunctions.balanced(car, 0.2, 0.5, 0.3), car);
    }

    private static void compare(String mode, PathFinder finder, Graph graph,
            Node start, Node end, CostFunction objective, VehicleProfile car) {
        Route route = finder.findPath(graph, start, end, objective);
        if (!route.isReachable()) {
            System.out.println(mode + " unreachable");
            return;
        }
        RouteMetrics metrics = CostCalculator.calculate(route.edges(), car);
        String path = String.join(" -> ", route.path().stream().map(Node::id).toList());
        System.out.printf(java.util.Locale.ROOT,
            "%-8s %s | %.2f km | %.2f min | %.2f L | direct %.2f THB | economic %.2f THB | %.2f kg CO2 | score %.4f%n",
            mode, path, metrics.distanceKm(), metrics.travelTimeMinutes(),
            metrics.fuelLiters(), metrics.directCost(), metrics.economicCost(),
            metrics.co2Kg(), route.optimizationScore());
    }
}
