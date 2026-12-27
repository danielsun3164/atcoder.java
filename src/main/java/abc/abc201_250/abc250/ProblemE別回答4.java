package abc.abc201_250.abc250;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/4518 の実装<br/>
 * https://atcoder.jp/contests/abc250/submissions/33595407 にも参考
 */
public class ProblemE別回答4 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray(),
					b = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray();
			Map<Integer, Integer> fa = new HashMap<>(), fb = new HashMap<>();
			IntStream.range(0, n).forEach(i -> {
				fa.putIfAbsent(a[i], i);
				fb.putIfAbsent(b[i], i);
			});
			int[] tab = new int[n + 1], tba = new int[n + 1];
			tab[0] = tba[0] = 0;
			IntStream.range(0, n).forEach(i -> {
				tab[i + 1] = (fb.containsKey(a[i])) ? Math.max(tab[i], fb.get(a[i])) : n;
				tba[i + 1] = (fa.containsKey(b[i])) ? Math.max(tba[i], fa.get(b[i])) : n;
			});
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			int q = scanner.nextInt();
			IntStream.range(0, q).forEach(i -> {
				int x = scanner.nextInt(), y = scanner.nextInt();
				sb.append(((tab[x] < y) && (tba[y] < x)) ? "Yes" : "No").append(System.lineSeparator());
			});
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
