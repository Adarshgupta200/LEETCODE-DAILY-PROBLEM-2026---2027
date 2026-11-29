import java.util.*;
class ProcessRestrictedFriendRequests {
    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int pu = find(requests[i][0]);
            int pv = find(requests[i][1]);

            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean ok = true;
            for (int[] r : restrictions) {
                int px = find(r[0]);
                int py = find(r[1]);
                if ((px == pu && py == pv) || (px == pv && py == pu)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                parent[pu] = pv;
                ans[i] = true;
            }
        }

        return ans;
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    public static void main(String[] args) {
        ProcessRestrictedFriendRequests obj = new ProcessRestrictedFriendRequests();

        int n1 = 3;
        int[][] restrictions1 = {{0, 1}};
        int[][] requests1 = {{0, 2}, {2, 1}};
        boolean[] result1 = obj.friendRequests(n1, restrictions1, requests1);
        System.out.println(Arrays.toString(result1)); // Output: [true, false]

        int n2 = 4;
        int[][] restrictions2 = {{0, 1}, {2, 3}};
        int[][] requests2 = {{0, 2}, {1, 3}, {0, 3}};
        boolean[] result2 = obj.friendRequests(n2, restrictions2, requests2);
        System.out.println(Arrays.toString(result2)); // Output: [true, true, false]    
    }
}