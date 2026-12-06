import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];
        for (int u : outDeg.keySet()) {
            int out = outDeg.getOrDefault(u, 0);
            int in = inDeg.getOrDefault(u, 0);
            if (out - in == 1) {
                start = u;
                break;
            }
        }

        List<Integer> order = new ArrayList<>(pairs.length + 1);
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> neighbors = adj.get(u);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.removeFirst());
            } else {
                order.add(stack.pop());
            }
        }

        Collections.reverse(order);
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = order.get(i);
            ans[i][1] = order.get(i + 1);
        }
        return ans;
    }
}