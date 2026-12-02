class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        // Create graph
        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Add edges
        for (List<Integer> pair : pairs) {

            int u = pair.get(0);
            int v = pair.get(1);

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];

        char[] ans = s.toCharArray();

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, graph, visited, indices, s);

                for (int index : indices) {
                    chars.add(s.charAt(index));
                }

                Collections.sort(indices);
                Collections.sort(chars);

                for (int j = 0; j < indices.size(); j++) {
                    ans[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(ans);
    }

    public void dfs(int node, List<Integer>[] graph,
                    boolean[] visited, List<Integer> indices,
                    String s) {

        visited[node] = true;

        indices.add(node);

        for (int next : graph[node]) {

            if (!visited[next]) {
                dfs(next, graph, visited, indices, s);
            }
        }
    }
}
