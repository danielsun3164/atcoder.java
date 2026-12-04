package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB57 {

	/** 32 */
	private static final int N = Integer.SIZE;
	/** 10 */
	private static final int TEN = 10;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			int[][] a = new int[N][n + 1];
			IntStream.rangeClosed(1, n).forEach(i -> a[0][i] = calc(i));
			IntStream.range(1, N)
					.forEach(i -> IntStream.rangeClosed(1, n).forEach(j -> a[i][j] = a[i - 1][a[i - 1][j]]));
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			IntStream.rangeClosed(1, n).forEach(i -> {
				int l = k, x = i, index = 0;
				while (l > 0) {
					if (1 == (1 & l)) {
						x = a[index][x];
					}
					index++;
					l >>= 1;
				}
				sb.append(x).append(System.lineSeparator());
			});
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	private static int calc(int n) {
		int m = n, result = n;
		while (m > 0) {
			result -= m % TEN;
			m /= TEN;
		}
		return result;
	}
}
