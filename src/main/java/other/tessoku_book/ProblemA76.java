package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA76 {

	/** mod対象数字 */
	private static final long MOD = 1_000_000_007L;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), w = scanner.nextInt(), l = scanner.nextInt(), r = scanner.nextInt();
			Integer[] x = new Integer[n + 3];
			x[0] = Integer.MIN_VALUE;
			x[1] = 0;
			IntStream.rangeClosed(2, n + 1).forEach(i -> x[i] = scanner.nextInt());
			x[n + 2] = w;
			long[] dp = new long[n + 3], sum = new long[n + 3];
			Arrays.fill(dp, 0);
			Arrays.fill(sum, 0);
			dp[0] = sum[0] = 0;
			dp[1] = sum[1] = 1;
			IntStream.rangeClosed(2, n + 2).forEach(i -> {
				int lIndex = ~Arrays.binarySearch(x, x[i] - r, (a, b) -> (a.compareTo(b) >= 0) ? 1 : -1),
						rIndex = ~Arrays.binarySearch(x, x[i] - l, (a, b) -> (a.compareTo(b) > 0) ? 1 : -1) - 1;
				dp[i] = (sum[rIndex] - sum[lIndex - 1] + MOD) % MOD;
				sum[i] = (sum[i - 1] + dp[i]) % MOD;
			});
			System.out.println(dp[n + 2]);
		}
	}
}
