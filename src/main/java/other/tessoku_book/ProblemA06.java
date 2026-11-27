package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA06 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), q = scanner.nextInt();
			long[] sum = new long[n + 1];
			Arrays.fill(sum, 0);
			IntStream.range(0, n).forEach(i -> sum[i + 1] = sum[i] + scanner.nextLong());
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int l = scanner.nextInt() - 1, r = scanner.nextInt();
				sb.append(sum[r] - sum[l]).append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
