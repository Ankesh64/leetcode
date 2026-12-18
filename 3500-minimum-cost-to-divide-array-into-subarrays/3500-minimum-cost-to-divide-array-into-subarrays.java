class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        long totalCost = 0;

        for (int x : cost) {
            totalCost += x;
        }

        List<long[]> hull = new ArrayList<>();
        hull.add(new long[]{0, 0});

        long sumNums = 0;
        long sumCost = 0;
        long ans = 0;

        int j = 0;

        for (int i = 0; i < nums.length; i++) {

            sumNums += nums[i];
            sumCost += cost[i];

            while (j + 1 < hull.size() &&
                hull.get(j + 1)[0] * sumNums + hull.get(j + 1)[1]
                <= hull.get(j)[0] * sumNums + hull.get(j)[1]) {
                j++;
            }

            long[] best = hull.get(j);

            ans = sumNums * sumCost + (long) k * totalCost
                  + best[0] * sumNums + best[1];

            long m = -sumCost;
            long b = ans - (long) k * sumCost;

            while (hull.size() - j >= 2) {

                long[] a = hull.get(hull.size() - 2);
                long[] c = hull.get(hull.size() - 1);

                if ((b - a[1]) * (a[0] - c[0])
                    <= (c[1] - a[1]) * (a[0] - m)) {
                    hull.remove(hull.size() - 1);
                } else {
                    break;
                }
            }

            hull.add(new long[]{m, b});
        }

        return ans;
    }
}
