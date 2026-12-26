package com.routewise.cost;

import com.routewise.algorithm.*;
import com.routewise.graph.Graph;
import com.routewise.model.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CostOptimizationTest {
    private final Node a = new Node("A");
    private final Node b = new Node("B");
    private final Node c = new Node("C");
    private final VehicleProfile car = new VehicleProfile(10, 30, 2, 120, 2.3);
    private final Graph graph = new Graph();
    private final PathFinder finder = new Dijkstra();

    @Test
    void calculatesAllCostsAcrossRoads() {
        RouteMetrics m = CostCalculator.calculate(List.of(
            new Edge(a, b, 10, 20, 5), new Edge(b, c, 10, 40, 10)), car);
        assertEquals(new RouteMetrics(20, 45, 2, 60, 15, 40, 90, 4.6), m);
        assertEquals(75, m.directCost());
        assertEquals(115, m.totalVehicleCost());
        assertEquals(205, m.economicCost());
    }

    @Test
    void preservesSelectedParallelRoadAndSeparatesScoreFromDistance() {
        graph.addEdge(a, b, 5, 10, 0);
        graph.addBidirectionalEdge(a, b, 10, 100, 5);
        assertEquals(5, finder.findPath(graph, a, b).totalDistanceKm());
        Route fast = finder.findPath(graph, a, b, CostFunctions.fastest());
        assertEquals(List.of(new Edge(a, b, 10, 100, 5)), fast.edges());
        assertEquals(10, fast.totalDistanceKm());
        assertEquals(6, fast.optimizationScore(), 1e-9);
        assertEquals(67, finder.findPath(graph, b, a, CostFunctions.economic(car)).optimizationScore());
    }

    @Test
    void cheapestAvoidsTollWhileBfsMinimizesHops() {
        graph.addEdge(a, c, 2, 40, 50);
        graph.addEdge(a, b, 2);
        graph.addEdge(b, c, 2);
        CostFunction cheap = CostFunctions.cheapest(car);
        for (PathFinder algorithm : List.of(finder, new AStar((x, y) -> 100))) {
            Route route = algorithm.findPath(graph, a, c, cheap);
            assertEquals(List.of(new Edge(a, b, 2), new Edge(b, c, 2)), route.edges());
            assertEquals(12, route.optimizationScore(), 1e-9);
        }
        assertEquals(1, new BFS().findPath(graph, a, c, cheap).optimizationScore());
    }

    @Test
    void balancedNormalizesWeightsAndUnits() {
        Edge road = new Edge(a, b, 10, 40, 20);
        assertEquals(0.6, CostFunctions.balanced(car, 2, 5, 3).weight(road), 1e-9);
    }

    @Test
    void rejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> graph.addEdge(a, b, 1, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> graph.addEdge(a, b, 1, 40, -1));
        assertThrows(IllegalArgumentException.class, () -> new VehicleProfile(0, 1, 1, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> CostFunctions.balanced(car, 0, 0, 0));
        graph.addEdge(a, b, 1);
        for (double invalid : new double[]{-1, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> finder.findPath(graph, a, b, e -> invalid));
        }
    }
}
