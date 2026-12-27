package abc.abc201_250.abc250;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

import ac_library.FenwickTree;

/**
 * 解説通りに実装したソースコード
 *
 * https://kazun-kyopro.hatenablog.com/entry/ABC/250/E の実装<br/>
 * https://atcoder.jp/contests/abc250/submissions/31555805 にも参考
 */
public class ProblemE別回答2 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray(),
					b = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray();
			Map<Integer, List<Integer>> map = new HashMap<>();
			IntStream.range(0, n).forEach(i -> map.computeIfAbsent(b[i], _ -> new ArrayList<>()).add(i));
			int q = scanner.nextInt();
			@SuppressWarnings("unchecked")
			List<Data>[] query = new List[n + 1];
			IntStream.rangeClosed(0, n).forEach(i -> query[i] = new ArrayList<>());
			IntStream.range(0, q).forEach(i -> {
				int x = scanner.nextInt() - 1, y = scanner.nextInt() - 1;
				query[x].add(new Data(y, i));
			});
			boolean[] answer = new boolean[q];
			long[] init = new long[n];
			Arrays.fill(init, -1);
			FenwickTree ft = new FenwickTree(init);
			Set<Integer> set = new HashSet<>();
			IntStream.range(0, n).forEach(i -> {
				if (!set.contains(a[i])) {
					set.add(a[i]);
					if (map.containsKey(a[i])) {
						List<Integer> list = map.get(a[i]);
						IntStream.range(0, list.size()).forEach(j -> ft.set(list.get(j), (j == 0) ? 1 : 0));
					}
				}
				query[i].forEach(data -> answer[data.index] = ft.sum(0, data.y + 1) == set.size());
			});
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			IntStream.range(0, q).forEach(i -> sb.append((answer[i]) ? "Yes" : "No").append(System.lineSeparator()));
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * y, indexを格納するクラス
	 */
	private static class Data {
		int y, index;

		Data(int y, int index) {
			this.y = y;
			this.index = index;
		}
	}
}
