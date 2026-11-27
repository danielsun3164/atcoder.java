package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA72 {

	/** 黒を表す文字 */
	private static final char BLACK = '#';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			@SuppressWarnings("unused")
			int h = scanner.nextInt(), w = scanner.nextInt(), k = scanner.nextInt();
			char[][] c = new char[h][];
			IntStream.range(0, h).forEach(i -> c[i] = scanner.next().toCharArray());
			int answer = 0;
			for (int t = 0; t < (1 << h); t++) {
				char[][] d = new char[h][];
				IntStream.range(0, h).forEach(i -> d[i] = c[i].clone());

				int remain = k;
				for (int i = 0; i < h; i++) {
					if (1 == (1 & (t >> i))) {
						remain--;
						Arrays.fill(d[i], BLACK);
					}
				}
				if (remain >= 0) {
					answer = Math.max(answer, paintRow(d, remain));
				}
			}
			System.out.println(answer);
		}
	}

	private static int paintRow(char[][] d, int remain) {
		int h = d.length, w = d[0].length;
		Data[] column = new Data[w];
		IntStream.range(0, w).forEach(
				j -> column[j] = new Data((int) IntStream.range(0, h).filter(i -> BLACK != d[i][j]).count(), j));
		Arrays.sort(column, (a, b) -> Integer.compare(b.count, a.count));
		IntStream.range(0, remain).forEach(j -> {
			int index = column[j].index;
			IntStream.range(0, h).forEach(i -> d[i][index] = BLACK);
		});
		return IntStream.range(0, h).map(i -> (int) IntStream.range(0, w).filter(j -> d[i][j] == BLACK).count()).sum();
	}

	/**
	 * count,indexを格納するクラス
	 */
	private static class Data {
		int count, index;

		Data(int count, int index) {
			super();
			this.count = count;
			this.index = index;
		}
	}
}
