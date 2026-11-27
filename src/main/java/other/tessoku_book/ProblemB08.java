package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB08 {

	/** 座標の最大値 */
	private static final int N = 1500;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[][] xy = new int[N][N], sum = new int[N + 1][N + 1];
			IntStream.rangeClosed(0, N).forEach(i -> Arrays.fill(sum[i], 0));
			IntStream.range(0, n).forEach(i -> xy[scanner.nextInt() - 1][scanner.nextInt() - 1]++);
			IntStream.range(0, N).forEach(i -> IntStream.range(0, N)
					.forEach(j -> sum[i + 1][j + 1] = sum[i][j + 1] + sum[i + 1][j] - sum[i][j] + xy[i][j]));
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			int q = scanner.nextInt();
			while (q-- > 0) {
				int a = scanner.nextInt() - 1, b = scanner.nextInt() - 1, c = scanner.nextInt(), d = scanner.nextInt();
				sb.append(sum[c][d] - sum[c][b] - sum[a][d] + sum[a][b]).append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
