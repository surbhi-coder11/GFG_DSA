import java.util.ArrayList;

class Solution {
    private int[] tree;
    private int[] arr;
    private int n;

    private int getState(int i) {
        if (arr[i] < arr[i + 1]) {
            return 1; // strictly increasing step
        } else if (arr[i] > arr[i + 1]) {
            return 2; // strictly decreasing step
        }
        return 0;     // equal step
    }

    private void build(int node, int l, int r) {
        if (l == r) {
            tree[node] = getState(l);
            return;
        }
        int mid = l + (r - l) / 2;
        build(2 * node + 1, l, mid);
        build(2 * node + 2, mid + 1, r);
        tree[node] = tree[2 * node + 1] | tree[2 * node + 2];
    }

    private void update(int node, int l, int r, int pos) {
        if (l == r) {
            tree[node] = getState(l);
            return;
        }
        int mid = l + (r - l) / 2;
        if (pos <= mid) {
            update(2 * node + 1, l, mid, pos);
        } else {
            update(2 * node + 2, mid + 1, r, pos);
        }
        tree[node] = tree[2 * node + 1] | tree[2 * node + 2];
    }

    private int query(int node, int l, int r, int ql, int qr) {
        if (ql <= l && r <= qr) {
            return tree[node];
        }
        int mid = l + (r - l) / 2;
        int res = 0;
        if (ql <= mid) {
            res |= query(2 * node + 1, l, mid, ql, qr);
        }
        if (qr > mid) {
            res |= query(2 * node + 2, mid + 1, r, ql, qr);
        }
        return res;
    }

    public ArrayList<Integer> processQueries(int[] arr, int[][] queries) {
        this.n = arr.length;
        this.arr = arr;
        ArrayList<Integer> ans = new ArrayList<>();

        if (n > 1) {
            this.tree = new int[4 * (n - 1)];
            build(0, 0, n - 2);
        }

        for (int[] q : queries) {
            int type = q[0];
            if (type == 1) {
                int idx = q[1] - 1; // convert 1-based index to 0-based
                int val = q[2];
                arr[idx] = val;

                if (n > 1) {
                    if (idx - 1 >= 0) {
                        update(0, 0, n - 2, idx - 1);
                    }
                    if (idx <= n - 2) {
                        update(0, 0, n - 2, idx);
                    }
                }
            } else {
                int l = q[1] - 1;
                int r = q[2] - 1;

                if (l == r) {
                    // Single-element subarray has all elements equal -> -1
                    ans.add(-1);
                } else {
                    int mask = query(0, 0, n - 2, l, r - 1);
                    if (mask == 1) {
                        ans.add(0);  // non-decreasing (and not all equal)
                    } else if (mask == 2) {
                        ans.add(1);  // non-increasing (and not all equal)
                    } else {
                        ans.add(-1); // mask == 0 (all equal) or mask == 3 (neither)
                    }
                }
            }
        }

        return ans;
    }
}