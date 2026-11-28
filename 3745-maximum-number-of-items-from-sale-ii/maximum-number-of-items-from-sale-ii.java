import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        long minPrice = Long.MAX_VALUE;
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            int f = item[0];
            long p = item[1];
            freq[f]++;
            if (p < minPrice) {
                minPrice = p;
            }
        }

        if (budget < minPrice) {
            return 0;
        }

        int[] multCount = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) continue;
            for (int m = f; m <= n; m += f) {
                multCount[f] += freq[m];
            }
        }

        List<long[]> deals = new ArrayList<>();
        for (int[] item : items) {
            int f = item[0];
            long p = item[1];
            int d = multCount[f] - 1;
            if (d > 0 && p < 2 * minPrice) {
                deals.add(new long[]{p, d});
            }
        }

        deals.sort(Comparator.comparingLong(a -> a[0]));

        long spent = 0;
        long twoForOneCount = 0;
        long maxTotal = budget / minPrice;

        for (long[] deal : deals) {
            long p = deal[0];
            long d = deal[1];
            long rem = budget - spent;
            if (rem < p) break;

            long take = Math.min(d, rem / p);

            if (take > 1) {
                long s1 = spent + (take - 1) * p;
                long c1 = twoForOneCount + (take - 1);
                maxTotal = Math.max(maxTotal, 2 * c1 + (budget - s1) / minPrice);
            }

            spent += take * p;
            twoForOneCount += take;
            maxTotal = Math.max(maxTotal, 2 * twoForOneCount + (budget - spent) / minPrice);
        }

        return (int) maxTotal;
    }
}