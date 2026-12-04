package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA62 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			@SuppressWarnings("unchecked")
			List<Integer>[] edges = new List[n];
			IntStream.range(0, n).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(0, m).forEach(i -> {
				int a = scanner.nextInt() - 1, b = scanner.nextInt() - 1;
				edges[a].add(b);
				edges[b].add(a);
			});
			boolean[] used = new boolean[n];
			Arrays.fill(used, false);
			dfs(0, edges, used);
			System.out.println((IntStream.range(0, n).filter(i -> !used[i]).count() > 0) ? "The graph is not connected."
					: "The graph is connected.");
		}
	}

	/**
	 * ノードが使用されたかどうかを再帰的に計算する
	 *
	 * @param now   現在計算しているノード
	 * @param edges 辺の一覧
	 * @param used  ノードが使用されたかどうかの配列
	 */
	private static void dfs(int now, List<Integer>[] edges, boolean[] used) {
		used[now] = true;
		for (int next : edges[now]) {
			if (!used[next]) {
				dfs(next, edges, used);
			}
		}
	}
}
