package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemC18 {

	/** 最大値 */
	private static final long INF = Long.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt() << 1;
			int[] a = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray();
			long[][] dp = new long[n][n];
			IntStream.range(0, n).forEach(i -> Arrays.fill(dp[i], INF));
			IntStream.range(0, n - 1).forEach(i -> dp[i][i + 1] = Math.abs(a[i] - a[i + 1]));
			IntStream.iterate(3, i -> i < n, i -> i + 2).forEach(i -> IntStream.range(0, n - i).forEach(j -> {
				int cl = j, cr = j + i;
				IntStream.range(cl, cr).forEach(k -> dp[cl][cr] = Math.min(dp[cl][cr], dp[cl][k] + dp[k + 1][cr]));
				dp[cl][cr] = Math.min(dp[cl][cr], dp[cl + 1][cr - 1] + Math.abs(a[cl] - a[cr]));
			}));
			System.out.println(dp[0][n - 1]);
		}
	}
}
