package com.dr206.adventOfCode.common

typealias Vertex = Vector

data class Edge2(val vertex1: Vertex, val vertex2: Vertex)

data class Graph(
    val vertices: List<Vertex>,
    val dimensions: Vector = Vector(
        vertices.maxOf { it.x },
        vertices.maxOf { it.y }
    )
) {
    val vertexAdjacencies: Map<Vertex, List<Vertex>> = vertices.associateWith {
        it.neighbours(dimensions)
    }
    val edges: List<Edge2> = vertexAdjacencies.flatMap { from ->
        from.value.map { Edge2(from.key, it) }
    }
}
