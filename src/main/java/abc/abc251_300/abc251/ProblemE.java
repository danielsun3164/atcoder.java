package abc.abc251_300.abc251;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc251/submissions/31606516 にも参考
 */
public class ProblemE {

	/** 最大値 */
	private static final long INF = Long.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			long[][] dp = new long[n + 1][2];
			IntStream.rangeClosed(0, n).forEach(i -> Arrays.fill(dp[i], INF));
			dp[0][0] = 0;
			dp[1][1] = a[0];
			IntStream.range(1, n).forEach(i -> IntStream.range(0, 2).forEach(t -> IntStream.range(0, 2)
					.forEach(f -> dp[i + 1][f] = Math.min(dp[i + 1][f], dp[i - t][f] + a[i]))));
			System.out.println(min(dp[n][0], dp[n][1], dp[n - 1][1]));
		}
	}

	/**
	 * 配列の最小値を取得する
	 *
	 * @param a 配列
	 * @return 配列の最小値
	 */
	static long min(long... a) {
		return Arrays.stream(a).min().getAsLong();
	}
}
