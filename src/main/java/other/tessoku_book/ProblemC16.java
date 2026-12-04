package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemC16 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			int[] a = new int[m], b = new int[m], vertS = new int[m + 1], vertT = new int[m + 1];
			long[] s = new long[m], t = new long[m];
			IntStream.range(0, m).forEach(i -> {
				a[i] = scanner.nextInt() - 1;
				s[i] = scanner.nextLong();
				b[i] = scanner.nextInt() - 1;
				t[i] = scanner.nextLong() + k;
			});
			List<Data> list = new ArrayList<>((m + n) << 1);
			IntStream.range(0, m).forEach(i -> {
				list.add(new Data(s[i], 2, i));
				list.add(new Data(t[i], 1, i));
			});
			IntStream.range(0, n).forEach(i -> {
				list.add(new Data(-1, 0, i));
				list.add(new Data(Integer.MAX_VALUE, 0, i));
			});
			list.sort((x, y) -> {
				if (x.s == y.s) {
					return (x.t == y.t) ? Integer.compare(x.index, y.index) : Integer.compare(x.t, y.t);
				} else {
					return Long.compare(x.s, y.s);
				}
			});

			// 各路線の頂点番号を求める
			// ここで、頂点番号は時刻の早い順に 1, 2, ..., List.size() となる
			IntStream.range(0, list.size()).forEach(i -> {
				switch (list.get(i).t) {
				case 1 -> vertT[list.get(i).index] = i + 1;
				case 2 -> vertS[list.get(i).index] = i + 1;
				}
			});
			// 各空港の頂点番号を求める(空港で待つことに対応する実線を求めるときに使う)
			@SuppressWarnings("unchecked")
			List<Integer>[] airports = new List[n];
			IntStream.range(0, n).forEach(i -> airports[i] = new ArrayList<>());
			IntStream.range(0, list.size()).forEach(i -> {
				switch (list.get(i).t) {
				case 0 -> airports[list.get(i).index].add(i + 1);
				case 1 -> airports[b[list.get(i).index]].add(i + 1);
				case 2 -> airports[a[list.get(i).index]].add(i + 1);
				}
			});
			@SuppressWarnings("unchecked")
			List<Path>[] edges = new List[list.size() + 2];
			IntStream.range(0, edges.length).forEach(i -> edges[i] = new ArrayList<>());
			// グラフを作る(辺が逆向きになっていることに注意!)
			// 路線に対応する辺(点線)
			IntStream.range(0, m).forEach(i -> edges[vertT[i]].add(new Path(vertS[i], 1)));
			// 空港で待つことに対応する辺
			IntStream.range(0, n).forEach(i -> IntStream.range(0, airports[i].size() - 1)
					.forEach(j -> edges[airports[i].get(j + 1)].add(new Path(airports[i].get(j), 0))));
			// グラフに始点(頂点 0)と終点(頂点 List.size()+1)を追加
			IntStream.range(0, n).forEach(i -> {
				edges[airports[i].get(0)].add(new Path(0, 0));
				edges[list.size() + 1].add(new Path(airports[i].get(airports[i].size() - 1), 0));
			});
			// 動的計画法によって dp[i] の値を求める
			// 頂点番号は時刻の早い順になっているので、dp[1] から順に計算すれば良い
			int[] dp = new int[list.size() + 2];
			Arrays.fill(dp, 0);
			IntStream.rangeClosed(1, list.size() + 1)
					.forEach(i -> edges[i].forEach(path -> dp[i] = Math.max(dp[i], dp[path.to] + path.cost)));
			System.out.println(dp[list.size() + 1]);
		}
	}

	/**
	 * 時刻、路線番号、出発到着（2:出発、1:到着）を表すクラス
	 */
	private static class Data {
		long s;
		int index, t;

		Data(long s, int t, int index) {
			this.s = s;
			this.t = t;
			this.index = index;
		}
	}

	/**
	 * to,costを表すクラス
	 */
	private static class Path {
		int to, cost;

		Path(int to, int cost) {
			this.to = to;
			this.cost = cost;
		}
	}
}
