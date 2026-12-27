package abc.abc201_250.abc250;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

import ac_library.DSU;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/3939 の実装<br/>
 * https://atcoder.jp/contests/abc250/submissions/31530093 にも参考
 */
public class ProblemEx別回答 {

	/** 最大値 */
	private static final long INF = Long.MAX_VALUE >> 1;
	/**  */
	private static Path[] dist;
	private static Queue<Path> que;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			@SuppressWarnings("unchecked")
			List<Path>[] edges = new List[n];
			IntStream.range(0, n).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(0, m).forEach(i -> {
				int a = scanner.nextInt() - 1, b = scanner.nextInt() - 1;
				long c = scanner.nextLong();
				edges[a].add(new Path(a, b, c));
				edges[b].add(new Path(b, a, c));
			});
			List<Path> hes = new ArrayList<>();
			dist = new Path[n];
			Arrays.fill(dist, new Path(n, n, INF));
			que = new PriorityQueue<>((x, y) -> Long.compare(x.c, y.c));
			IntStream.range(0, k).forEach(i -> push(i, i, 0));
			boolean[] visited = new boolean[n];
			Arrays.fill(visited, false);
			while (!que.isEmpty()) {
				Path now = que.poll();
				if (!visited[now.a]) {
					visited[now.a] = true;
					edges[now.a].forEach(next -> {
						if (visited[next.b]) {
							hes.add(new Path(dist[next.b].b, now.b, dist[next.b].c + now.c + next.c));
						} else {
							push(next.b, now.b, now.c + next.c);
						}
					});
				}
			}
			hes.sort((h1, h2) -> Long.compare(h2.c, h1.c));
			int q = scanner.nextInt();
			DSU dsu = new DSU(k);
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			IntStream.range(0, q).forEach(i -> {
				int x = scanner.nextInt() - 1, y = scanner.nextInt() - 1;
				long t = scanner.nextLong();
				while (!hes.isEmpty() && (hes.get(hes.size() - 1).c <= t)) {
					Path back = hes.get(hes.size() - 1);
					dsu.merge(back.a, back.b);
					hes.remove(hes.size() - 1);
				}
				sb.append(dsu.same(x, y) ? "Yes" : "No").append(System.lineSeparator());
			});
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	private static void push(int a, int b, long c) {
		if (dist[a].c > c) {
			que.add(dist[a] = new Path(a, b, c));
		}
	}

	/**
	 * a,b,cを格納するクラス
	 */
	private static class Path {
		int a, b;
		long c;

		Path(int a, int b, long c) {
			this.a = a;
			this.b = b;
			this.c = c;
		}
	}
}
