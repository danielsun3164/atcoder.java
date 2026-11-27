package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB11 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			Integer[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).sorted().boxed().toArray(Integer[]::new);
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			int q = scanner.nextInt();
			while (q-- > 0) {
				int x = scanner.nextInt();
				sb.append(lowerBound(a, x)).append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	private static int lowerBound(Integer[] a, Integer x) {
		return ~Arrays.binarySearch(a, x, (p, q) -> (p.compareTo(q) >= 0) ? 1 : -1);
	}
}
