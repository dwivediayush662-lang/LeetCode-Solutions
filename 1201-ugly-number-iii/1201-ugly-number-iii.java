class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        // The answer is guaranteed to be at most 2 * 10^9
        long high = 2000000000L; 
        
        // Precalculate LCMs to avoid doing it inside the loop
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(a, bc);
        
        while (low < high) {
            long mid = low + (high - low) / 2;
            
            // Count how many ugly numbers are <= mid
            long count = (mid / a) + (mid / b) + (mid / c) 
                       - (mid / ab) - (mid / bc) - (mid / ac) 
                       + (mid / abc);
            
            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        
        return (int) low;
    }
    
    // Helper method to find Greatest Common Divisor (GCD)
    private long gcd(long x, long y) {
        if (y == 0) {
            return x;
        }
        return gcd(y, x % y);
    }
    
    // Helper method to find Least Common Multiple (LCM)
    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}