package abc.abc201_250.abc250;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/3909 の実装<br/>
 * https://atcoder.jp/contests/abc250/submissions/31376344 にも参考
 */
public class ProblemE別回答3 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray(),
					b = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray();
			// SA\SB、SB\SA、SA∩SB
			Set<Integer> aSet = new HashSet<>(), bSet = new HashSet<>(), abSet = new HashSet<>();
			int r = 0;
			int[][] list = new int[n][];
			for (int i = 0; i < n; i++) {
				if (abSet.contains(a[i])) {
					list[i] = list[i - 1].clone();
				} else {
					if (bSet.contains(a[i])) {
						bSet.remove(a[i]);
						abSet.add(a[i]);
					} else {
						aSet.add(a[i]);
					}
					// SA＼SBが空になるか、SB＼SAが非空になるまでSBを増やす
					while ((r < n) && !aSet.isEmpty() && bSet.isEmpty()) {
						if (aSet.contains(b[r])) {
							aSet.remove(b[r]);
							abSet.add(b[r]);
						} else if (!abSet.contains(b[r])) {
							bSet.add(b[r]);
						}
						r++;
					}
					if (!aSet.isEmpty()) {
						// SA＼SB, SB＼SAがともに非空なら解なし
						list[i] = new int[] { n, n };
					} else {
						// SA＼SB, SB＼SAがともに空なら解あり
						// SBを増やせるだけ増やす
						int l = r - 1;
						while ((r < n) && abSet.contains(b[r])) {
							r++;
						}
						list[i] = new int[] { l, r };
					}
				}
			}
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			int q = scanner.nextInt();
			IntStream.range(0, q).forEach(i -> {
				int x = scanner.nextInt() - 1, y = scanner.nextInt() - 1;
				sb.append(((list[x][0] <= y) && (y < list[x][1])) ? "Yes" : "No").append(System.lineSeparator());
			});
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
