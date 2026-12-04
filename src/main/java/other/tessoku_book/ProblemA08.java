package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA08 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int h = scanner.nextInt(), w = scanner.nextInt();
			int[][] sum = new int[h + 1][w + 1];
			IntStream.rangeClosed(0, h).forEach(i -> Arrays.fill(sum[i], 0));
			IntStream.range(0, h).forEach(i -> IntStream.range(0, w)
					.forEach(j -> sum[i + 1][j + 1] = sum[i][j + 1] + sum[i + 1][j] - sum[i][j] + scanner.nextInt()));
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
