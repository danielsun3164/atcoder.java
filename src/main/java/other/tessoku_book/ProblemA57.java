package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA57 {

	/** 32 */
	private static final int N = Integer.SIZE;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), q = scanner.nextInt();
			int[][] a = new int[N][n];
			IntStream.range(0, n).forEach(i -> a[0][i] = scanner.nextInt() - 1);
			IntStream.range(1, N).forEach(i -> IntStream.range(0, n).forEach(j -> a[i][j] = a[i - 1][a[i - 1][j]]));
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int x = scanner.nextInt() - 1, y = scanner.nextInt(), index = 0;
				while (y > 0) {
					if (1 == (1 & y)) {
						x = a[index][x];
					}
					index++;
					y >>= 1;
				}
				sb.append(x + 1).append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
