package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemA09 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int h = scanner.nextInt(), w = scanner.nextInt(), n = scanner.nextInt();
			int[][] sum = new int[h + 1][w + 1];
			IntStream.rangeClosed(0, h).forEach(i -> Arrays.fill(sum[i], 0));
			IntStream.range(0, n).forEach(i -> {
				int a = scanner.nextInt() - 1, b = scanner.nextInt() - 1, c = scanner.nextInt(), d = scanner.nextInt();
				sum[a][b]++;
				sum[c][b]--;
				sum[a][d]--;
				sum[c][d]++;
			});
			IntStream.range(1, h).forEach(i -> IntStream.range(0, w).forEach(j -> sum[i][j] += sum[i - 1][j]));
			IntStream.range(1, w).forEach(j -> IntStream.range(0, h).forEach(i -> sum[i][j] += sum[i][j - 1]));
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			IntStream.range(0, h).forEach(i -> sb.append(
					IntStream.range(0, w).mapToObj(j -> String.valueOf(sum[i][j])).collect(Collectors.joining(" ")))
					.append(System.lineSeparator()));
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
