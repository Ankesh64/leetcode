class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        List<Integer>[] groups = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groups[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groups[group[i]].add(i);
        }

        List<Integer> result = new ArrayList<>();

        for (int g : groupOrder) {

            Queue<Integer> q = new LinkedList<>();

            for (int item : groups[g]) {
                if (itemIndegree[item] == 0) {
                    q.offer(item);
                }
            }

            int count = 0;

            while (!q.isEmpty()) {
                int curr = q.poll();

                result.add(curr);
                count++;

                for (int next : itemGraph[curr]) {
                    itemIndegree[next]--;

                    if (itemIndegree[next] == 0) {
                        q.offer(next);
                    }
                }
            }

            if (count != groups[g].size()) {
                return new int[0];
            }
        }

        int[] ans = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int size) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {
            int curr = q.poll();
            order.add(curr);

            for (int next : graph[curr]) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return order;
    }
}
