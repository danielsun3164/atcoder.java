package abc.abc201_250.abc250;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB {

	/** 白いタイルを表す文字 */
	private static final char WHITE = '.';
	/** 黒いタイルを表す文字 */
	private static final char BLACK = '#';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), a = scanner.nextInt(), b = scanner.nextInt();
			boolean[][] s = new boolean[a * n][b * n];
			IntStream.range(0, n).forEach(i -> IntStream.range(0, n).forEach(j -> {
				boolean now = (1 == (1 & (i + j)));
				IntStream.range(0, a).forEach(k -> IntStream.range(0, b).forEach(l -> s[i * a + k][j * b + l] = now));
			}));
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			IntStream.range(0, a * n).forEach(i -> {
				IntStream.range(0, b * n).forEach(j -> sb.append(s[i][j] ? BLACK : WHITE));
				sb.append(System.lineSeparator());
			});
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
