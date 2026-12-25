class Solution {
    private static final int MOD = 1_000_000_007;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) {
            return (int) (arr[n] % MOD);
        }

        // Prefix products modulo MOD.
        // Note: Standard modular division (pref[i] / pref[i - k]) fails if any
        // element is 0 or shares factors with MOD, so we handle 0s with a count
        // and use modular inverse when safe (fallback to direct product if needed).
        long[] pref = new long[n + 1];
        int[] zeroCount = new int[n + 1];

        pref[0] = 1;
        for (int i = 0; i < k; i++) {
            long val = arr[i] % MOD;
            if (val == 0) {
                zeroCount[i + 1] = zeroCount[i] + 1;
                pref[i + 1] = pref[i];
            } else {
                zeroCount[i + 1] = zeroCount[i];
                pref[i + 1] = (pref[i] * val) % MOD;
            }
        }

        for (int i = k; i <= n; i++) {
            int zerosInWindow = zeroCount[i] - zeroCount[i - k];
            long term;

            if (zerosInWindow > 0) {
                term = 0;
            } else if (pref[i - k] != 0 && gcd((int) pref[i - k], MOD) == 1) {
                long inv = modPow(pref[i - k], MOD - 2, MOD);
                term = (pref[i] * inv) % MOD;
            } else {
                // Fallback: recompute product of previous k terms directly
                term = 1;
                for (int j = i - k; j < i; j++) {
                    long v = (j < k) ? (arr[j] % MOD) : pref[j];
                    term = (term * v) % MOD;
                }
            }

            if (i < n) {
                if (term == 0) {
                    zeroCount[i + 1] = zeroCount[i] + 1;
                    pref[i + 1] = pref[i];
                } else {
                    zeroCount[i + 1] = zeroCount[i];
                    pref[i + 1] = (pref[i] * term) % MOD;
                }
            } else {
                return (int) term;
            }
        }

        return 0;
    }

    private long modPow(long base, long exp, int mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}