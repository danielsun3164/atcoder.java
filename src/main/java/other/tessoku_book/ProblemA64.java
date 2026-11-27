package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA64 {

	/** 最大値 */
	private static final long INF = Long.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			@SuppressWarnings("unchecked")
			List<Path>[] edges = new List[n];
			IntStream.range(0, n).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(0, m).forEach(i -> {
				int a = scanner.nextInt() - 1, b = scanner.nextInt() - 1, c = scanner.nextInt();
				edges[a].add(new Path(b, c));
				edges[b].add(new Path(a, c));
			});
			long[] dist = dijkstra(0, edges);
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			Arrays.stream(dist).forEach(di -> sb.append((INF == di) ? -1 : di).append(System.lineSeparator()));
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * ダイクストラ法でstartからすべてのノードへの距離の一覧計算する
	 *
	 * @param start 開始ノード
	 * @param edges 辺の一覧
	 * @return startからすべてのノードへの距離の一覧
	 */
	private static long[] dijkstra(int start, List<Path>[] edges) {
		long[] dist = new long[edges.length];
		Arrays.fill(dist, INF);
		Queue<Path> que = new PriorityQueue<>((a, b) -> Long.compare(a.cost, b.cost));
		dist[start] = 0L;
		que.add(new Path(start, 0L));
		while (!que.isEmpty()) {
			Path now = que.poll();
			if (now.cost == dist[now.to]) {
				for (Path next : edges[now.to]) {
					if (dist[next.to] > dist[now.to] + next.cost) {
						dist[next.to] = dist[now.to] + next.cost;
						que.add(new Path(next.to, dist[next.to]));
					}
				}
			}
		}
		return dist;
	}

	/**
	 * パスを表すクラス
	 */
	private static class Path {
		int to;
		long cost;

		Path(int to, long cost) {
			super();
			this.to = to;
			this.cost = cost;
		}
	}
}
