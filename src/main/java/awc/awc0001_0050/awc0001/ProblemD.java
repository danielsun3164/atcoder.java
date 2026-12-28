package awc.awc0001_0050.awc0001;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemD {

	/** 初期値 */
	private static final long INF = -1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			int[] a = new int[n], b = new int[n];
			IntStream.range(0, n).forEach(i -> {
				a[i] = scanner.nextInt();
				b[i] = scanner.nextInt();
			});
			long[][] dp = new long[n + 1][m + 1];
			IntStream.rangeClosed(0, n).forEach(i -> {
				Arrays.fill(dp[i], INF);
				dp[i][m] = 0;
			});
			IntStream.range(0, n)
					.forEach(i -> IntStream.iterate(m, j -> j >= b[i], j -> j - 1).forEach(j -> IntStream
							.iterate(i, l -> l >= Math.max(0, i - k + 1), l -> l - 1).filter(l -> dp[l][j] != INF)
							.forEach(l -> dp[i + 1][j - b[i]] = Math.max(dp[i + 1][j - b[i]], dp[l][j] + a[i]))));
			System.out
					.println(
							IntStream
									.rangeClosed(1, n).mapToLong(i -> IntStream.rangeClosed(0, m)
											.filter(j -> dp[i][j] != -INF).mapToLong(j -> dp[i][j]).max().getAsLong())
									.max().getAsLong());
		}
	}
}
