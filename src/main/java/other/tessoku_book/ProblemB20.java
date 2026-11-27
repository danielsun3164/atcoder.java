package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemB20 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			char[] s = scanner.next().toCharArray(), t = scanner.next().toCharArray();
			int n = s.length, m = t.length;
			int[][] dp = new int[2][m + 1];
			IntStream.rangeClosed(0, m).forEach(i -> dp[0][i] = i);
			IntStream.range(0, n).forEach(i -> {
				dp[(i + 1) & 1][0] = dp[i & 1][0] + 1;
				IntStream.range(0, m).forEach(j -> dp[(i + 1) & 1][j + 1] = min(dp[i & 1][j + 1] + 1,
						dp[(i + 1) & 1][j] + 1, dp[i & 1][j] + ((s[i] == t[j]) ? 0 : 1)));
			});
			System.out.println(dp[n & 1][m]);
		}
	}

	/**
	 * 引数aの中の最小値を返す
	 *
	 * @param a
	 * @return 引数aの中の最小値
	 */
	private static int min(int... a) {
		return Arrays.stream(a).min().getAsInt();
	}
}
