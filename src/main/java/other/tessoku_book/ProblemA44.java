package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA44 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), q = scanner.nextInt();
			int[] a = IntStream.rangeClosed(1, n).toArray();
			boolean reverse = false;
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int t = scanner.nextInt();
				if (1 == t) {
					int x = scanner.nextInt(), y = scanner.nextInt();
					a[reverse ? n - x : x - 1] = y;
				} else if (2 == t) {
					reverse = !reverse;
				} else {
					int x = scanner.nextInt();
					sb.append(a[reverse ? n - x : x - 1]).append(System.lineSeparator());
				}
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
