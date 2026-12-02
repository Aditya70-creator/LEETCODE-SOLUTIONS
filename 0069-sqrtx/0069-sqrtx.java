class Solution {
    public int mySqrt(int x) {
        if (x < 2) return x;

        long n = x;
        long guess = x;

        while (guess * guess > n) {
            guess = (guess + n / guess) / 2;
        }

        return (int) guess;
    }
}