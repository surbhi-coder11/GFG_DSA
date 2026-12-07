import java.util.ArrayList;
import java.util.List;

class Solution {
    private static class Node {
        int total;
        int prefix;
        int suffix;
        int maxSum;

        Node(int val) {
            this.total = val;
            this.prefix = val;
            this.suffix = val;
            this.maxSum = val;
        }

        Node(int total, int prefix, int suffix, int maxSum) {
            this.total = total;
            this.prefix = prefix;
            this.suffix = suffix;
            this.maxSum = maxSum;
        }
    }

    private Node[] tree;
    private int[] arr;

    private Node merge(Node left, Node right) {
        int total = left.total + right.total;
        int prefix = Math.max(left.prefix, left.total + right.prefix);
        int suffix = Math.max(right.suffix, right.total + left.suffix);
        int maxSum = Math.max(Math.max(left.maxSum, right.maxSum), left.suffix + right.prefix);
        return new Node(total, prefix, suffix, maxSum);
    }

    private void build(int idx, int l, int r) {
        if (l == r) {
            tree[idx] = new Node(arr[l]);
            return;
        }
        int mid = l + (r - l) / 2;
        build(2 * idx + 1, l, mid);
        build(2 * idx + 2, mid + 1, r);
        tree[idx] = merge(tree[2 * idx + 1], tree[2 * idx + 2]);
    }

    private void update(int idx, int l, int r, int pos, int val) {
        if (l == r) {
            tree[idx] = new Node(val);
            return;
        }
        int mid = l + (r - l) / 2;
        if (pos <= mid) {
            update(2 * idx + 1, l, mid, pos, val);
        } else {
            update(2 * idx + 2, mid + 1, r, pos, val);
        }
        tree[idx] = merge(tree[2 * idx + 1], tree[2 * idx + 2]);
    }

    private Node query(int idx, int l, int r, int ql, int qr) {
        if (ql <= l && r <= qr) {
            return tree[idx];
        }
        int mid = l + (r - l) / 2;
        if (qr <= mid) {
            return query(2 * idx + 1, l, mid, ql, qr);
        }
        if (ql > mid) {
            return query(2 * idx + 2, mid + 1, r, ql, qr);
        }
        Node leftRes = query(2 * idx + 1, l, mid, ql, qr);
        Node rightRes = query(2 * idx + 2, mid + 1, r, ql, qr);
        return merge(leftRes, rightRes);
    }

    public int[] largestSumQueries(int[] arr, int[][] queries) {
        int n = arr.length;
        this.arr = arr;
        this.tree = new Node[4 * n];
        build(0, 0, n - 1);

        List<Integer> results = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                update(0, 0, n - 1, q[1], q[2]);
            } else {
                results.add(query(0, 0, n - 1, q[1], q[2]).maxSum);
            }
        }

        int[] ans = new int[results.size()];
        for (int i = 0; i < results.size(); i++) {
            ans[i] = results.get(i);
        }
        return ans;
    }
}