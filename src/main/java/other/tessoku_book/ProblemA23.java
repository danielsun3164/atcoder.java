package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA23 {

	/** 最大値 */
	private static final int INF = Integer.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			int[] a = IntStream.range(0, m).map(i -> IntStream.range(0, n).map(j -> (scanner.nextInt() << j)).sum())
					.toArray();
			int[][] dp = new int[2][1 << n];
			Arrays.fill(dp[0], INF);
			dp[0][0] = 0;
			IntStream.range(0, m).forEach(i -> {
				dp[(i + 1) & 1] = Arrays.copyOf(dp[i & 1], 1 << n);
				IntStream.range(0, 1 << n).filter(j -> INF != dp[i & 1][j]).forEach(
						j -> dp[(i + 1) & 1][j | a[i]] = Math.min(dp[(i + 1) & 1][j | a[i]], dp[i & 1][j] + 1));
			});
			System.out.println((INF == dp[m & 1][(1 << n) - 1]) ? -1 : dp[m & 1][(1 << n) - 1]);
		}
	}
}
