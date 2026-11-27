package other.tessoku_book;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA73 {
	/** 最大値 */
	private static final int INF = Integer.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			@SuppressWarnings("unchecked")
			List<Path>[] edges = new List[n];
			IntStream.range(0, n).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(0, m).forEach(_ -> {
				int a = scanner.nextInt() - 1, b = scanner.nextInt() - 1, c = scanner.nextInt(), d = scanner.nextInt();
				edges[a].add(new Path(b, c, d));
				edges[b].add(new Path(a, c, d));
			});
			Queue<Path> que = new PriorityQueue<>(
					(x, y) -> (x.cost == y.cost) ? Integer.compare(y.d, x.d) : Integer.compare(x.cost, y.cost));
			Path[] dist = new Path[n];
			IntStream.range(0, n).forEach(i -> dist[i] = new Path(i, INF, 0));
			que.add(dist[0] = new Path(0, 0, 0));
			while (!que.isEmpty()) {
				Path now = que.poll();
				for (Path next : edges[now.to]) {
					if ((dist[next.to].cost > now.cost + next.cost)
							|| ((dist[next.to].cost == now.cost + next.cost) && (dist[next.to].d < now.d + next.d))) {
						dist[next.to].cost = now.cost + next.cost;
						dist[next.to].d = now.d + next.d;
						que.add(dist[next.to]);
					}
				}
			}
			System.out.println(dist[n - 1].cost + " " + dist[n - 1].d);
		}
	}

	/**
	 * to,cost,dを格納するクラス
	 */
	private static class Path {
		int to, cost, d;

		Path(int to, int cost, int d) {
			super();
			this.to = to;
			this.cost = cost;
			this.d = d;
		}
	}
}
