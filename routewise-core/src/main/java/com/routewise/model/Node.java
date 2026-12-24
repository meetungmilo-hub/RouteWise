
package com.routewise.model;

public record Node(String id) {

    public Node {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                "Node ID must not be blank"
            );
        }
    }
}
