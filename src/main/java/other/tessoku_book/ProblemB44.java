package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB44 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[][] a = new int[n][];
			IntStream.range(0, n).forEach(i -> a[i] = IntStream.range(0, n).map(j -> scanner.nextInt()).toArray());
			int q = scanner.nextInt();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int t = scanner.nextInt(), x = scanner.nextInt() - 1, y = scanner.nextInt() - 1;
				if (1 == t) {
					int[] at = a[x];
					a[x] = a[y];
					a[y] = at;
				} else {
					sb.append(a[x][y]).append(System.lineSeparator());
				}
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
