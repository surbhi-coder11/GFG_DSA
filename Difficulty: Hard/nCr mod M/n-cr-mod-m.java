class Solution {
    private static final int MOD = 1_000_003;
    private static final long[] fact = new long[MOD];
    private static final long[] invFact = new long[MOD];

    static {
        fact[0] = 1;
        for (int i = 1; i < MOD; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }
        invFact[MOD - 1] = modPow(fact[MOD - 1], MOD - 2, MOD);
        for (int i = MOD - 2; i >= 0; i--) {
            invFact[i] = (invFact[i + 1] * (i + 1)) % MOD;
        }
    }

    public int nCr(int n, int r) {
        if (r < 0 || r > n) return 0;
        if (r == 0 || r == n) return 1;

        long ans = 1;
        while (n > 0 || r > 0) {
            int ni = n % MOD;
            int ri = r % MOD;
            if (ri > ni) return 0;
            ans = (ans * nCrSmall(ni, ri)) % MOD;
            n /= MOD;
            r /= MOD;
        }
        return (int) ans;
    }

    private static long nCrSmall(int n, int r) {
        if (r < 0 || r > n) return 0;
        return (((fact[n] * invFact[r]) % MOD) * invFact[n - r]) % MOD;
    }

    private static long modPow(long base, long exp, long mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}