import java.util.*;

class Solution {
    private int[] bit;
    private int n;

    private void add(int i, int delta) {
        for (; i <= n; i += i & -i) {
            bit[i] += delta;
        }
    }

    // Finds the smallest 1-based index with prefix sum >= k in O(log n)
    private int findKth(int k) {
        int idx = 0;
        int bitMask = Integer.highestOneBit(n);
        for (; bitMask > 0; bitMask >>= 1) {
            int next = idx + bitMask;
            if (next <= n && bit[next] < k) {
                k -= bit[next];
                idx = next;
            }
        }
        return idx + 1;
    }

    public ArrayList<Integer> rotation(int n) {
        this.n = n;
        bit = new int[n + 1];

        // Initially all n slots are empty (value = 1)
        for (int i = 1; i <= n; i++) {
            add(i, 1);
        }

        int[] res = new int[n];
        int pos = 0;
        int rem = n;

        for (int k = 1; k <= n; k++) {
            pos = (pos + k) % rem;          // Skip k empty slots in O(1)
            int slot = findKth(pos + 1);    // Find actual 1-based index in O(log n)
            res[slot - 1] = k;
            add(slot, -1);                  // Mark slot as filled
            rem--;
            if (rem > 0 && pos == rem) {
                pos = 0;                    // Wrap around if we removed the last slot
            }
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int val : res) {
            ans.add(val);
        }
        return ans;
    }
}