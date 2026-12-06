package abc.abc201_250.abc249;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc249/editorial/3844 の実装
 */
public class ProblemE別回答 {

	/** 英文字の数 */
	private static final int N = 26;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long p = scanner.nextLong();
			long[][] dp = new long[n + 10][n + 10];
			IntStream.range(0, n + 10).forEach(i -> Arrays.fill(dp[i], 0L));
			dp[0][0] = powMod(N - 1, p - 2, p) * N % p;
			IntStream.range(0, n).forEach(i -> {
				if (i > 0) {
					IntStream.range(0, n).forEach(j -> dp[i][j + 1] = (dp[i][j + 1] + dp[i][j]) % p);
				}
				IntStream.range(0, n).forEach(j -> {
					long ways = dp[i][j] * (N - 1) % p;
					int l = 1, k = 1;
					while (l <= n - j) {
						int r = Math.min(l * 10, n - j + 3), di = k + 1;
						dp[i + di][j + l] = (dp[i + di][j + l] + ways) % p;
						dp[i + di][j + r] = (dp[i + di][j + r] - ways + p) % p;
						l *= 10;
						k++;
					}
				});
			});
			System.out.println(IntStream.range(0, n).mapToLong(i -> dp[i][n]).sum() % p);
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
