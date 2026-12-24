package com.routewise;

import com.routewise.model.Edge;
import com.routewise.model.Node;

public class App {

    public static void main(String[] args) {

        Node a = new Node("A");
        Node b = new Node("B");

        Edge road = new Edge(a, b, 4.0);

        System.out.println(road.from().id());
        System.out.println(road.to().id());
        System.out.println(road.distanceKm());
    }
}
