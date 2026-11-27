package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemB64 {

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
			int[] prev = dijkstra(0, edges);
			int now = n - 1;
			List<Integer> answer = new ArrayList<>();
			while (-1 != prev[now]) {
				answer.add(now + 1);
				now = prev[now];
			}
			answer.add(now + 1);
			Collections.reverse(answer);
			System.out.println(answer.stream().map(ai -> ai.toString()).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * ダイクストラ法でstartからのルートを計算する
	 *
	 * @param start 開始ノード
	 * @param edges 辺の一覧
	 * @return 各ノードの直前のノードの一覧
	 */
	private static int[] dijkstra(int start, List<Path>[] edges) {
		long[] dist = new long[edges.length];
		Arrays.fill(dist, INF);
		int[] prev = new int[edges.length];
		Arrays.fill(prev, -1);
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
						prev[next.to] = now.to;
					}
				}
			}
		}
		return prev;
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
