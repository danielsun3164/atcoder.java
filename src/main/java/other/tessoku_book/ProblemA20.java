package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA20 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			char[] s = scanner.next().toCharArray(), t = scanner.next().toCharArray();
			int n = s.length, m = t.length;
			int[][] dp = new int[2][m + 1];
			IntStream.range(0, 2).forEach(i -> Arrays.fill(dp[i], 0));
			dp[0][0] = 0;
			IntStream.range(0, n).forEach(i -> IntStream.range(0, m).forEach(j -> {
				dp[(i + 1) & 1][j + 1] = Math.max(dp[i & 1][j + 1], dp[(i + 1) & 1][j]);
				if (s[i] == t[j]) {
					dp[(i + 1) & 1][j + 1] = Math.max(dp[(i + 1) & 1][j + 1], dp[i & 1][j] + 1);
				}
			}));
			System.out.println(dp[n & 1][m]);
		}
	}
}
