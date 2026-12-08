
class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;

        if (n == 1) {
            return mat[0][0];
        }

        int s = 0;

        for (int i = 0; i < n; i++) {
            s += mat[i][i];
            s += mat[i][n - i - 1];
        }

        if (n % 2 == 0)
            return s;

        return s - mat[n / 2][n / 2];
    }
}
