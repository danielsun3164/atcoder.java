package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemB23別回答 {

	/** 最大値 */
	private static final double INF = Double.MAX_VALUE;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] x = new int[n], y = new int[n];
			IntStream.range(0, n).forEach(i -> {
				x[i] = scanner.nextInt();
				y[i] = scanner.nextInt();
			});
			double[][] dp = new double[1 << n][n];
			IntStream.range(0, 1 << n).forEach(i -> Arrays.fill(dp[i], INF));
			dp[0][0] = 0.0d;
			IntStream.range(0, 1 << n).forEach(i -> IntStream.range(0, n).filter(j -> INF != dp[i][j])
					.forEach(j -> IntStream.range(0, n).filter(k -> 0 == (i & (1 << k))).forEach(k -> {
						double d = Math.hypot(x[j] - x[k], y[j] - y[k]);
						dp[i | (1 << k)][k] = Math.min(dp[i | (1 << k)][k], dp[i][j] + d);
					})));
			System.out.println(dp[(1 << n) - 1][0]);
		}
	}
}
