package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemC12 {

	/** 最小値 */
	private static final int INF = Integer.MAX_VALUE;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			int[] a = new int[m], b = new int[m];
			IntStream.range(0, m).forEach(i -> {
				a[i] = scanner.nextInt();
				b[i] = scanner.nextInt();
			});
			int[][] dp = new int[k + 1][n + 1];
			IntStream.rangeClosed(0, k).forEach(i -> Arrays.fill(dp[i], -INF));
			dp[0][0] = 0;
			IntStream.rangeClosed(1, k)
					.forEach(i -> IntStream.rangeClosed(1, n).forEach(j -> IntStream.rangeClosed(0, j - 1)
							.forEach(l -> dp[i][j] = Math.max(dp[i][j], dp[i - 1][l] + score(a, b, l + 1, j)))));
			System.out.println(dp[k][n]);
		}
	}

	/**
	 * l ページ目から r ページ目までの間に、何個のつながりがあるかを計算する
	 *
	 * @param a
	 * @param b
	 * @param l
	 * @param r
	 * @return l ページ目から r ページ目までの間に、何個のつながりがあるか
	 */
	private static int score(int[] a, int[] b, int l, int r) {
		return (int) IntStream.range(0, a.length).filter(i -> (l <= a[i]) && (b[i]) <= r).count();
	}
}
