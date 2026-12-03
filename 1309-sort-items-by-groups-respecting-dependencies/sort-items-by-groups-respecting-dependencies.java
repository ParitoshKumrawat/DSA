
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create both graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Step 3: Build graph edges
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[i] == group[prev]) {

                    // Same group: item dependency
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: group dependency
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topologically sort groups
        List<Integer> sortedGroups =
                topologicalSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 5: Topologically sort items
        List<Integer> sortedItems =
                topologicalSort(itemGraph, itemIndegree);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Step 6: Collect items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            groupItems.get(group[item]).add(item);
        }

        // Step 7: Construct final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : sortedGroups) {

            for (int item : groupItems.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topologicalSort(
            List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();

        // Add all nodes with indegree 0
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
}
