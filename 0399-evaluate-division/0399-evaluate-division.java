public class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        // 1. Build weighted directed graph
        Map<String, Map<String, Double>> graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String u = equations.get(i).get(0);
            String v = equations.get(i).get(1);
            double val = values[i];

            graph.computeIfAbsent(u, k -> new HashMap<>()).put(v, val);
            graph.computeIfAbsent(v, k -> new HashMap<>()).put(u, 1.0 / val);
        }

        // 2. Evaluate each query using DFS
        double[] results = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            String src = queries.get(i).get(0);
            String dst = queries.get(i).get(1);

            if (!graph.containsKey(src) || !graph.containsKey(dst)) {
                results[i] = -1.0;
            } else if (src.equals(dst)) {
                results[i] = 1.0;
            } else {
                results[i] = dfs(graph, src, dst, 1.0, new HashSet<>());
            }
        }

        return results;
    }

    private double dfs(Map<String, Map<String, Double>> graph, String curr, String target,
                       double product, Set<String> visited) {
        visited.add(curr);

        Map<String, Double> neighbors = graph.get(curr);
        if (neighbors.containsKey(target)) {
            return product * neighbors.get(target);
        }

        for (Map.Entry<String, Double> entry : neighbors.entrySet()) {
            String next = entry.getKey();
            if (!visited.contains(next)) {
                double res = dfs(graph, next, target, product * entry.getValue(), visited);
                if (res != -1.0) {
                    return res;
                }
            }
        }

        return -1.0;
    }
}