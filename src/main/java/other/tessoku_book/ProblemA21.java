package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA21 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] p = new int[n], a = new int[n];
			IntStream.range(0, n).forEach(i -> {
				p[i] = scanner.nextInt() - 1;
				a[i] = scanner.nextInt();
			});
			int[][] dp = new int[n][n];
			IntStream.range(0, n).forEach(i -> Arrays.fill(dp[i], 0));
			dp[0][n - 1] = 0;
			IntStream.range(0, n - 1).map(i -> n - 2 - i)
					.forEach(length -> IntStream.range(0, n - length).forEach(l -> {
						int r = l + length;
						if (0 == l) {
							dp[l][r] = dp[l][r + 1] + (((p[r + 1] >= l) && (p[r + 1] <= r)) ? a[r + 1] : 0);
						} else if (n - 1 == r) {
							dp[l][r] = dp[l - 1][r] + (((p[l - 1] >= l) && p[l - 1] <= r) ? a[l - 1] : 0);
						} else {
							dp[l][r] = Math.max(dp[l - 1][r] + (((p[l - 1] >= l) && p[l - 1] <= r) ? a[l - 1] : 0),
									dp[l][r + 1] + (((p[r + 1] >= l) && (p[r + 1] <= r)) ? a[r + 1] : 0));
						}
					}));
			System.out.println(IntStream.range(0, n).map(i -> dp[i][i]).max().getAsInt());
		}
	}
}
