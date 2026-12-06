package arc.arc001_050.arc001;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC {

	/** チェスボードのサイズ */
	private static final int N = 8;
	/** 空のマス */
	private static final char EMPTY = '.';
	/** クイーン */
	private static final char QUEEN = 'Q';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			char[][] c = IntStream.range(0, N).mapToObj(_ -> scanner.next().toCharArray()).toArray(char[][]::new);
			if (check(c) && process(c, 3)) {
				Arrays.stream(c).forEach(System.out::println);
			} else {
				System.out.println("No Answer");
			}
		}
	}

	/**
	 * 今現在のチェスボードに矛盾があるかをチェックする<br/>
	 * https://atcoder.jp/contests/arc001/submissions/13242900 を参考に追加
	 *
	 * @param c チェスボードを表す配列
	 * @return 今現在のチェスボードに矛盾があるか
	 */
	private static boolean check(char[][] c) {
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				if (EMPTY != c[i][j]) {
					c[i][j] = EMPTY;
					if (!ok(c, i, j)) {
						return false;
					}
					c[i][j] = QUEEN;
				}
			}
		}
		return true;
	}

	/**
	 * チェスボードに8つのクイーンを再帰的に配置する
	 *
	 * @param c     チェスボードを表す配列
	 * @param count クイーンの数
	 * @return 成功したかどうか
	 */
	private static boolean process(char[][] c, int count) {
		if (N == count) {
			return true;
		}
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				if (ok(c, i, j)) {
					c[i][j] = QUEEN;
					if (process(c, count + 1)) {
						check(c);
						return true;
					}
					c[i][j] = EMPTY;
				}
			}
		}
		return false;
	}

	/**
	 * チェスボードのi行目、j列目にクイーンが配置できるかを判定する
	 *
	 * @param c チェスボードを表す配列
	 * @param x 行数
	 * @param y 列数
	 * @return チェスボードのi行目、j列目にクイーンが配置できるか
	 */
	private static boolean ok(char[][] c, int x, int y) {
		for (int i = 0; i < N; i++) {
			if ((EMPTY != c[x][i]) || (EMPTY != c[i][y])) {
				return false;
			}
		}
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				if ((Math.abs(i - x) == Math.abs(j - y)) && (EMPTY != c[i][j])) {
					return false;
				}
			}
		}
		return true;
	}
}
