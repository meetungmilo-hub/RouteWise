package com.routewise.algorithm;

import com.routewise.cost.*;
import com.routewise.graph.Graph;
import com.routewise.model.*;

public interface PathFinder {

    default Route findPath(
            Graph graph,
            Node start,
            Node destination) {

        return findPath(
            graph,
            start,
            destination,
            CostFunctions.shortest()
        );
    }

    Route findPath(
        Graph graph,
        Node start,
        Node destination,
        CostFunction costFunction
    );
}
