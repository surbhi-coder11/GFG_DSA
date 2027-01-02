class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return countAtMost(arr, r) - countAtMost(arr, l - 1);
    }

    private int countAtMost(int[] arr, int bound) {
        int total = 0;
        int currentRun = 0;

        for (int value : arr) {
            if (value <= bound) {
                currentRun++;
                total += currentRun;
            } else {
                currentRun = 0;
            }
        }

        return total;
    }
}