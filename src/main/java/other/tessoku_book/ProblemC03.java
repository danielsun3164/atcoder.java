package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC03 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int d = scanner.nextInt();
			int[] a = IntStream.range(0, d).map(_ -> scanner.nextInt()).toArray(), b = new int[d];
			b[0] = a[0];
			IntStream.range(1, d).forEach(i -> b[i] = b[i - 1] + a[i]);
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			int q = scanner.nextInt();
			while (q-- > 0) {
				int s = scanner.nextInt(), t = scanner.nextInt();
				sb.append((b[s - 1] == b[t - 1]) ? "Same" : ((b[s - 1] > b[t - 1]) ? s : t))
						.append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
