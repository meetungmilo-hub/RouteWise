package com.routewise.cost;

import com.routewise.model.Edge;

@FunctionalInterface
public interface CostFunction {

    double weight(Edge edge);
}
