package abc.abc201_250.abc250;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/3948 の実装<br/>
 * https://atcoder.jp/contests/abc250/submissions/31533581 にも参考
 */
public class ProblemE別回答1 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = new int[n], b = new int[n];
			Map<Integer, Integer> map = new HashMap<>();
			int count = input(scanner, n, map, a, 0);
			input(scanner, n, map, b, count);
			int[] bkIndNm = new int[n];
			boolean[] bOk = new boolean[n];
			{
				Set<Integer> set = new HashSet<>();
				int bMax = -1;
				for (int i = 0; i < n; i++) {
					set.add(b[i]);
					bkIndNm[i] = set.size();
					bMax = Math.max(bMax, b[i]);
					bOk[i] = (bkIndNm[i] == bMax + 1);
				}
			}
			int[] akIndNm = new int[n];
			{
				Set<Integer> set = new HashSet<>();
				for (int i = 0; i < n; i++) {
					set.add(a[i]);
					akIndNm[i] = set.size();
				}
			}
			int q = scanner.nextInt();
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int x = scanner.nextInt() - 1, y = scanner.nextInt() - 1;
				sb.append(((akIndNm[x] == bkIndNm[y]) && bOk[y]) ? "Yes" : "No").append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * 配列の要素を入力し、連番へ変換する
	 *
	 * @param scanner
	 * @param n       要素数
	 * @param map     要素の変換方法を保存するマップ
	 * @param a       変換後データを保存する配列
	 * @param count   要素数のカウンタ
	 * @return 処理後の要素数のカウンタ
	 */
	private static int input(Scanner scanner, int n, Map<Integer, Integer> map, int[] a, int count) {
		for (int i = 0; i < n; i++) {
			int ai = scanner.nextInt();
			if (map.containsKey(ai)) {
				a[i] = map.get(ai);
			} else {
				map.put(ai, count);
				a[i] = count++;
			}
		}
		return count;
	}
}
