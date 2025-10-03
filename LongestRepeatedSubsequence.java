public class LongestRepeatedSubsequence {
    public static int LRS(String a, String b) {
        int n = a.length();
        int m = b.length();
        int[][] c = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1) && i != j) {
                    c[i][j] = 1 + c[i - 1][j - 1];
                } else {
                    c[i][j] = Math.max(c[i - 1][j], c[i][j - 1]);
                }
            }
        }
        System.out.println("DP matrix:");
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }

        return c[n][m];
    }
    public static void main(String[] args) {
        String s1 = "AABEBCDD";
        String s2 = "AABEBCDD";

        int length = LRS(s1, s2);
        System.out.println("Length of Longest Repeated Subsequence: " + length);
    }
}
