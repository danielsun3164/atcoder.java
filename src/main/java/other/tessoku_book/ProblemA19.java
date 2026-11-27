package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA19 {

	/** 最大値 */
	private static final long INF = Long.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), w = scanner.nextInt();
			int[] ws = new int[n];
			long[] v = new long[n];
			IntStream.range(0, n).forEach(i -> {
				ws[i] = scanner.nextInt();
				v[i] = scanner.nextLong();
			});
			long[][] dp = new long[2][w + 1];
			Arrays.fill(dp[0], -INF);
			dp[0][0] = 0L;
			IntStream.range(0, n).forEach(i -> IntStream.rangeClosed(0, w).forEach(j -> {
				dp[(i + 1) & 1][j] = dp[i & 1][j];
				if (j >= ws[i]) {
					dp[(i + 1) & 1][j] = Math.max(dp[(i + 1) & 1][j], dp[i & 1][j - ws[i]] + v[i]);
				}
			}));
			System.out.println(IntStream.rangeClosed(0, w).mapToLong(i -> dp[n & 1][i]).max().getAsLong());
		}
	}
}
