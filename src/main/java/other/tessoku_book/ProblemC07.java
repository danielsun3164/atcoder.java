package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC07 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] c = IntStream.range(0, n).map(_ -> scanner.nextInt()).sorted().toArray();
			Long[] sum = new Long[n + 1];
			sum[0] = 0L;
			IntStream.range(0, n).forEach(i -> sum[i + 1] = sum[i] + c[i]);
			int q = scanner.nextInt();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				long x = scanner.nextLong();
				sb.append(~Arrays.binarySearch(sum, x, (a, b) -> (a.compareTo(b) > 0) ? 1 : -1) - 1)
						.append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
