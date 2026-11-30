
class Solution {

    long countDigits(long x) {
        long total = 0;
        long start = 1;
        long end = 9;
        long digits = 1;

        while (start <= x) {
            long last = Math.min(x, end);

            total += (last - start + 1) * digits;

            start *= 10;
            end = end * 10 + 9;
            digits++;
        }

        return total;
    }

    public int findNthDigit(int n) {

        long low = 1, high = n;

        // Find smallest number whose digit count >= n
        while (low < high) {
            long mid = low + (high - low) / 2;

            if (countDigits(mid) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        long number = low;

        long before = countDigits(number - 1);

        int index = (int)(n - before - 1);

        return String.valueOf(number).charAt(index) - '0';
    }
}
