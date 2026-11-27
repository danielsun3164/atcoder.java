package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA25 {

	/** 黒を表す文字 */
	private static final char BLACK = '#';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int h = scanner.nextInt(), w = scanner.nextInt();
			char[][] c = new char[h][];
			IntStream.range(0, h).forEach(i -> c[i] = scanner.next().toCharArray());
			long[][] dp = new long[h][w];
			IntStream.range(0, h).forEach(i -> Arrays.fill(dp[i], 0L));
			dp[0][0] = 1L;
			IntStream.range(0, h)
					.forEach(i -> IntStream.range(0, w).filter(j -> !((0 == i) && (0 == j)) && (BLACK != c[i][j]))
							.forEach(j -> dp[i][j] = ((i > 0) ? dp[i - 1][j] : 0L) + ((j > 0) ? dp[i][j - 1] : 0L)));
			System.out.println(dp[h - 1][w - 1]);
		}
	}
}
