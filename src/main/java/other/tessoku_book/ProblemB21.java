package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemB21 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			char[] s = scanner.next().toCharArray();
			int[][] dp = new int[n][n];
			IntStream.range(0, n).forEach(i -> {
				Arrays.fill(dp[i], 0);
				dp[i][i] = 1;
			});
			IntStream.range(0, n - 1).forEach(i -> dp[i][i + 1] = (s[i] == s[i + 1]) ? 2 : 1);
			IntStream.range(2, n).forEach(length -> IntStream.range(0, n - length).forEach(l -> {
				int r = l + length;
				dp[l][r] = (s[l] == s[r]) ? max(dp[l][r - 1], dp[l + 1][r], dp[l + 1][r - 1] + 2)
						: max(dp[l][r - 1], dp[l + 1][r]);
			}));
			System.out.println(dp[0][n - 1]);
		}
	}

	/**
	 * 引数aの中の最大値を返す
	 *
	 * @param a
	 * @return 引数aの中の最大値
	 */
	private static int max(int... a) {
		return Arrays.stream(a).max().getAsInt();
	}
}
