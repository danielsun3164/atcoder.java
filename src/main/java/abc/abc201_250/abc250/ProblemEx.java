package abc.abc201_250.abc250;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import ac_library.DSU;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/3908 最小全域木の実装<br/>
 * https://atcoder.jp/contests/abc250/submissions/31371270 にも参考
 */
public class ProblemEx {

	/** 最大値 */
	private static final long INF = Long.MAX_VALUE >> 1;
	/**  */
	private static Path[][] dist;
	private static Queue<Path> que;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			@SuppressWarnings("unchecked")
			List<Integer>[] edges = new List[n];
			IntStream.range(0, n).forEach(i -> edges[i] = new ArrayList<>());
			int[] a = new int[m], b = new int[m];
			long[] c = new long[m];
			IntStream.range(0, m).forEach(i -> {
				a[i] = scanner.nextInt() - 1;
				b[i] = scanner.nextInt() - 1;
				c[i] = scanner.nextLong();
				edges[a[i]].add(i);
				edges[b[i]].add(i);
			});
			DSU dsu = new DSU(k);
			que = new PriorityQueue<>((x, y) -> Long.compare(x.c, y.c));
			List<Path> pq = new ArrayList<>();
			while (dsu.size(0) != k) {
				List<Integer> leader = IntStream.range(0, k).map(dsu::leader).boxed().collect(Collectors.toList());
				get(edges, a, b, c, leader);
				Path[] temp = new Path[k];
				IntStream.range(0, k).forEach(i -> temp[i] = new Path(INF, 0, 0));
				IntStream.range(0, k).forEach(i -> {
					Path x = dist[i][0];
					if (leader.get(x.a) == leader.get(i)) {
						x = dist[i][1];
					}
					if (temp[leader.get(i)].c > x.c) {
						temp[leader.get(i)] = new Path(x.c, i, x.a);
					}
				});
				Arrays.stream(temp).filter(t -> (t.c != INF) && !dsu.same(t.a, t.b)).forEach(t -> {
					dsu.merge(t.a, t.b);
					pq.add(t);
				});
			}
			int q = scanner.nextInt();
			int[] x = new int[q], y = new int[q];
			long[] t = new long[q];
			IntStream.range(0, q).forEach(i -> {
				x[i] = scanner.nextInt() - 1;
				y[i] = scanner.nextInt() - 1;
				t[i] = scanner.nextLong();
			});
			pq.sort((pqi, pqj) -> Long.compare(pqj.c, pqi.c));
			DSU dsu2 = new DSU(k);
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			IntStream.range(0, q).forEach(i -> {
				while (!pq.isEmpty() && (pq.get(pq.size() - 1).c <= t[i])) {
					Path back = pq.get(pq.size() - 1);
					dsu2.merge(back.a, back.b);
					pq.remove(pq.size() - 1);
				}
				sb.append(dsu2.same(x[i], y[i]) ? "Yes" : "No").append(System.lineSeparator());
			});
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	private static void get(List<Integer>[] edges, int[] a, int[] b, long[] c, List<Integer> leader) {
		int n = edges.length, k = leader.size();
		leader.add(-1);
		dist = new Path[n][2];
		IntStream.range(0, n).forEach(i -> Arrays.fill(dist[i], new Path(INF, k, 0)));
		IntStream.range(0, k).forEach(i -> {
			dist[i][0] = new Path(0, i, 0);
			que.add(new Path(0, i, i));
		});
		while (!que.isEmpty()) {
			Path now = que.poll();
			if ((dist[now.a][0].c != now.c) && (dist[now.a][1].c != now.c)) {
				continue;
			}
			edges[now.a].forEach(next -> {
				int vv = a[next] ^ b[next] ^ now.a;
				long nc = now.c + c[next];
				for (int j = 0; j < 2; j++) {
					if (dist[vv][j].c > nc) {
						if (leader.get(dist[vv][j].a).equals(leader.get(now.b))) {
							dist[vv][j] = new Path(nc, now.b, 0);
							que.add(new Path(nc, vv, now.b));
							break;
						} else {
							if (0 == j) {
								dist[vv][j + 1] = dist[vv][j];
							}
							dist[vv][j] = new Path(nc, now.b, 0);
							que.add(new Path(nc, vv, now.b));
							break;
						}
					} else if (leader.get(dist[vv][j].a).equals(leader.get(now.b))) {
						break;
					}
				}
			});
		}
	}

	/**
	 * a,b,cを格納するクラス
	 */
	private static class Path {
		int a, b;
		long c;

		Path(long c, int a, int b) {
			this.a = a;
			this.b = b;
			this.c = c;
		}
	}
}
