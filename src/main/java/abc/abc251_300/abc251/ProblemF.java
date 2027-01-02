package abc.abc251_300.abc251;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc251/editorial/3967 の実装
 */
public class ProblemF {

	// TLE対策のため、変数をメンバ変数として定義
	/** 辺の一覧 */
	private static List<Integer>[] edges;
	/** 各ノードが使われているかどうかの配列 */
	private static boolean[] visited;
	private static List<int[]> t1, t2;

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			edges = new List[n + 1];
			IntStream.rangeClosed(0, n).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(0, m).forEach(_ -> {
				int u = scanner.nextInt(), v = scanner.nextInt();
				edges[u].add(v);
				edges[v].add(u);
			});
			visited = new boolean[n + 1];
			Arrays.fill(visited, false);
			t1 = new ArrayList<>();
			t2 = new ArrayList<>();
			dfs(1);
			bfs();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			t1.forEach(t1i -> sb.append(t1i[0]).append(" ").append(t1i[1]).append(System.lineSeparator()));
			t2.forEach(t2i -> sb.append(t2i[0]).append(" ").append(t2i[1]).append(System.lineSeparator()));
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * DFS
	 *
	 * @param now 今計算しているノード
	 */
	private static void dfs(int now) {
		visited[now] = true;
		for (int next : edges[now]) {
			if (!visited[next]) {
				t1.add(new int[] { now, next });
				dfs(next);
			}
		}
	}

	/**
	 * BFS
	 */
	private static void bfs() {
		int n = edges.length;
		visited = new boolean[n];
		Arrays.fill(visited, false);
		Queue<Integer> que = new ArrayDeque<>();
		que.add(1);
		visited[1] = true;
		while (!que.isEmpty()) {
			int now = que.poll();
			for (int next : edges[now]) {
				if (!visited[next]) {
					visited[next] = true;
					t2.add(new int[] { now, next });
					que.add(next);
				}
			}
		}
	}
}
