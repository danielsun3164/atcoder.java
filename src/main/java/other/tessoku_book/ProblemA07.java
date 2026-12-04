package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA07 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int d = scanner.nextInt(), n = scanner.nextInt();
			long[] sum = new long[d + 1];
			Arrays.fill(sum, 0);
			IntStream.range(0, n).forEach(i -> {
				int l = scanner.nextInt() - 1, r = scanner.nextInt();
				sum[l]++;
				sum[r]--;
			});
			IntStream.range(1, d).forEach(i -> sum[i] += sum[i - 1]);
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			IntStream.range(0, d).forEach(i -> sb.append(sum[i]).append(System.lineSeparator()));
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
