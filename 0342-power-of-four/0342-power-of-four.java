class Solution {
    private boolean func(int copy) {
        if (copy == 1) return true;             // ✅ Base case
        if (copy == 0 || copy % 4 != 0) return false; // 🚫 Not divisible
        return func(copy / 4);                  // 🔄 Recursive step
    }

    public boolean isPowerOfFour(int n) {
        if (n <= 0) return false;               // ➕ Must be positive
        return func(n);
    }
}