package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB19 {

	/** 最大値 */
	private static final long INF = Long.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), w = scanner.nextInt();
			long[] ws = new long[n];
			int[] v = new int[n];
			int maxV = IntStream.range(0, n).map(i -> {
				ws[i] = scanner.nextLong();
				return v[i] = scanner.nextInt();
			}).max().getAsInt();
			long[][] dp = new long[2][maxV * n + 1];
			Arrays.fill(dp[0], INF);
			dp[0][0] = 0L;
			IntStream.range(0, n).forEach(i -> IntStream.rangeClosed(0, maxV * n).forEach(j -> {
				dp[(i + 1) & 1][j] = dp[i & 1][j];
				if ((j >= v[i]) && (dp[i & 1][j - v[i]] + ws[i] <= w)) {
					dp[(i + 1) & 1][j] = Math.min(dp[(i + 1) & 1][j], dp[i & 1][j - v[i]] + ws[i]);
				}
			}));
			System.out.println(IntStream.range(0, maxV * n).map(i -> maxV * n - i).filter(i -> dp[n & 1][i] < INF)
					.findFirst().getAsInt());
		}
	}
}
