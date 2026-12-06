package abc.abc201_250.abc249;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc249/editorial/3840 の実装
 */
public class ProblemE {

	/** 英文字の数 */
	private static final int N = 26;
	/** TENS[i]は10^iとなる配列 */
	private static final int[] TENS = { 1, 10, 100, 1000, 10_000 };

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long p = scanner.nextLong();
			long[][] dp = new long[n + 1][n + 1], sum = new long[n + 2][n + 2];
			IntStream.rangeClosed(0, n).forEach(i -> Arrays.fill(dp[i], 0L));
			IntStream.rangeClosed(0, n + 1).forEach(i -> Arrays.fill(sum[i], 0L));
			dp[0][0] = powMod(N - 1, p - 2, p) * N % p;
			Arrays.fill(sum[0], 1, n + 1, dp[0][0]);
			IntStream.rangeClosed(1, n).forEach(i -> IntStream.rangeClosed(1, n).forEach(j -> {
				IntStream.range(1, TENS.length).filter(k -> i >= k + 1).forEach(k -> {
					int x = Math.max(j - TENS[k - 1] + 1, 0), y = Math.max((j - TENS[k] + 1), 0);
					dp[i][j] = (dp[i][j] + (sum[i - k - 1][x] - sum[i - k - 1][y] + p) * (N - 1)) % p;
				});
				sum[i][j + 1] = (sum[i][j] + dp[i][j]) % p;
			}));
			System.out.println(IntStream.range(1, n).mapToLong(i -> dp[i][n]).sum() % p);
		}
	}

	/**
	 * n^m mod p を計算する
	 *
	 * @param n
	 * @param m
	 * @param p
	 * @return n^m mod p
	 */
	private static long powMod(long n, long m, long p) {
		long result = 1L;
		while (m > 0) {
			if (1L == (1L & m)) {
				result = result * n % p;
			}
			n = n * n % p;
			m >>= 1;
		}
		return result;
	}
}
