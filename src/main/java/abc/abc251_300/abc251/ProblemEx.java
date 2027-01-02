package abc.abc251_300.abc251;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc251/editorial/3954 の解法1：p^kずつ「ジャンプ」する実装<br/>
 * https://atcoder.jp/contests/abc251/submissions/31623465 にも参考
 */
public class ProblemEx {

	/** mod対象数字 */
	private static final int MOD = 7;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			List<Data> list = new ArrayList<>(m);
			for (int i = 0; i < m; i++) {
				list.add(new Data(scanner.nextInt(), scanner.nextInt()));
			}
			int x = 0;
			for (int i = n; i > k; i -= x) {
				x = 1;
				while ((long) (x * MOD) <= i - k) {
					x *= MOD;
				}
				list = lift(list, x);
			}
			System.out.println(decode(list));
		}
	}

	private static int i, s, j, t;

	private static List<Data> lift(List<Data> list, int x) {
		i = s = j = t = 0;
		List<Data> result = new ArrayList<>();
		for (ascR(list, x); j != list.size();) {
			int value = list.get(i).a + list.get(j).a;
			if (value >= MOD) {
				value -= MOD;
			}
			int length = Math.min(list.get(i).c - s, list.get(j).c - t);
			result.add(new Data(value, length));
			ascL(list, length);
			ascR(list, length);
		}
		return result;
	}

	private static void ascL(List<Data> list, int x) {
		while (x > 0) {
			int rest = list.get(i).c - s;
			if (x < rest) {
				break;
			}
			x -= rest;
			i++;
			s = 0;
		}
		s += x;
	}

	private static void ascR(List<Data> list, int x) {
		while (x > 0) {
			int rest = list.get(j).c - t;
			if (x < rest) {
				break;
			}
			x -= rest;
			j++;
			t = 0;
		}
		t += x;
	}

	/**
	 * 連長圧縮した列を文字列へ変換
	 *
	 * @param list 連長圧縮した列
	 * @return 文字列
	 */
	private static String decode(List<Data> list) {
		StringBuilder sb = new StringBuilder();
		list.forEach(data -> IntStream.range(0, data.c).forEach(_ -> sb.append(data.a).append(" ")));
		sb.deleteCharAt(sb.length() - 1);
		return sb.toString();
	}

	/**
	 * a,cを格納するクラス
	 */
	private static class Data {
		int a, c;

		Data(int a, int c) {
			this.a = a;
			this.c = c;
		}
	}
}
