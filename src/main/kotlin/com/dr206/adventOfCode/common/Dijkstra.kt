package com.dr206.adventOfCode.common

// Source: https://gist.github.com/trygvea/6067a744ee67c2f0447c3c7f5b715d62#file-shortestpathalgorithm-kt

data class Edge(val node1: Vector, val node2: Vector, val distance: Int = 1)

/**
 * See https://en.wikipedia.org/wiki/Dijkstra%27s_algorithm
 */
fun findShortestPath(edges: List<Edge>, source: Vector, target: Vector): ShortestPathResult {

    // Note: this implementation uses similar variable names as the algorithm given do.
    // We found it more important to align with the algorithm than to use possibly more sensible naming.

    val dist = mutableMapOf<Vector, Int>()
    val prev = mutableMapOf<Vector, Vector?>()
    val q = findDistinctNodes(edges)

    q.forEach { v ->
        dist[v] = Integer.MAX_VALUE
        prev[v] = null
    }
    dist[source] = 0

    while (q.isNotEmpty()) {
        val u = q.minByOrNull { dist[it] ?: 0 }
        q.remove(u)

        if (u == target) {
            break // Found the shortest path to target
        }
        edges
            .filter { it.node1 == u }
            .forEach { edge ->
                val v = edge.node2
                val alt = (dist[u] ?: 0) + edge.distance
                if (alt < (dist[v] ?: 0)) {
                    dist[v] = alt
                    prev[v] = u
                }
            }
    }

    return ShortestPathResult(prev, dist, source, target)
}

private fun findDistinctNodes(edges: List<Edge>): MutableSet<Vector> {
    val nodes = mutableSetOf<Vector>()
    edges.forEach {
        nodes.add(it.node1)
        nodes.add(it.node2)
    }
    return nodes
}

/**
 * Traverse result
 */
data class ShortestPathResult(val prev: Map<Vector, Vector?>, val dist: Map<Vector, Int>, val source: Vector, val target: Vector) {

    fun shortestPath(from: Vector = source, to: Vector = target, list: List<Vector> = emptyList()): List<Vector> {
        val last = prev[to] ?: return if (from == to) {
            list + to
        } else {
            emptyList()
        }
        return shortestPath(from, last, list) + to
    }

    fun exists(distances: Map<Vector, Int> = dist, to: Vector = target): Boolean {
        if (distances.containsKey(to)) {
            return distances[to]!! > 0
        }
        return false
    }

    fun shortestDistance(): Int? {
        val shortest = dist[target]
        if (shortest == Integer.MAX_VALUE) {
            return null
        }
        return shortest
    }
}

