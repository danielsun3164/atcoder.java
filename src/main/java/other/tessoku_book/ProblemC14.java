package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemC14 {

	/** 最大値 */
	private static final int INF = Integer.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			@SuppressWarnings("unchecked")
			List<Path>[] edges = new List[n];
			IntStream.range(0, n).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(0, m).forEach(_ -> {
				int a = scanner.nextInt() - 1, b = scanner.nextInt() - 1, c = scanner.nextInt();
				edges[a].add(new Path(b, c));
				edges[b].add(new Path(a, c));
			});
			int[] dist1 = dijkstra(edges, 0), distN = dijkstra(edges, n - 1);
			System.out.println(IntStream.range(0, n).filter(i -> dist1[i] + distN[i] == dist1[n - 1]).count());
		}
	}

	/**
	 * 始点 start でダイクストラ法を行う関数
	 *
	 * @param edges
	 * @param start
	 */
	private static int[] dijkstra(List<Path>[] edges, int start) {
		int n = edges.length;
		boolean[] kakutei = new boolean[n];
		Arrays.fill(kakutei, false);
		int[] dist = new int[n];
		Arrays.fill(dist, INF);

		dist[start] = 0;
		Queue<Path> que = new PriorityQueue<>((a, b) -> Integer.compare(a.cost, b.cost));
		que.add(new Path(start, 0));
		while (!que.isEmpty()) {
			int now = que.poll().to;
			if (!kakutei[now]) {
				kakutei[now] = true;
				edges[now].forEach(next -> {
					if (dist[next.to] > dist[now] + next.cost) {
						dist[next.to] = dist[now] + next.cost;
						que.add(new Path(next.to, dist[next.to]));
					}
				});
			}
		}
		return dist;
	}

	/**
	 * 道路を表すクラス
	 */
	private static class Path {
		int to, cost;

		Path(int to, int cost) {
			this.to = to;
			this.cost = cost;
		}
	}
}
