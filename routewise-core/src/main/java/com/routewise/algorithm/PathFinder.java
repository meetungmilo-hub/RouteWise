
package com.routewise.algorithm;

import com.routewise.graph.Graph;
import com.routewise.model.Node;
import com.routewise.model.Route;

public interface PathFinder {

    Route findPath(
        Graph graph,
        Node start,
        Node destination
    );
}
