package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA35 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			int[][] dp = new int[n][n];
			System.arraycopy(a, 0, dp[n - 1], 0, n);
			IntStream.range(1, n).map(i -> n - 1 - i)
					.forEach(i -> IntStream.rangeClosed(0, i)
							.forEach(j -> dp[i][j] = (0 == (i & 1)) ? Math.max(dp[i + 1][j], dp[i + 1][j + 1])
									: Math.min(dp[i + 1][j], dp[i + 1][j + 1])));
			System.out.println(dp[0][0]);
		}
	}
}
