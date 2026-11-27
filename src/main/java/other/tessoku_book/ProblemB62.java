package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemB62 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			@SuppressWarnings("unchecked")
			List<Integer>[] edges = new List[n + 1];
			IntStream.rangeClosed(1, n).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(0, m).forEach(i -> {
				int a = scanner.nextInt(), b = scanner.nextInt();
				edges[a].add(b);
				edges[b].add(a);
			});
			List<Integer> answer = new ArrayList<>();
			boolean[] used = new boolean[n + 1];
			Arrays.fill(used, false);
			dfs(1, edges, used, answer);
			System.out.println(answer.stream().map(ai -> ai.toString()).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * 頂点1から頂点Nまでの単純パスを計算する
	 *
	 * @param now    現在の頂点
	 * @param edges  パスの一覧
	 * @param used   各頂点が使ったかどうかの一覧
	 * @param answer 結果パス
	 * @return 結果が存在するかどうか
	 */
	private static boolean dfs(int now, List<Integer>[] edges, boolean[] used, List<Integer> answer) {
		answer.add(now);
		used[now] = true;
		if (edges.length - 1 == now) {
			return true;
		}
		for (int next : edges[now]) {
			if (!used[next]) {
				if (dfs(next, edges, used, answer)) {
					return true;
				}
			}
		}
		used[now] = false;
		answer.remove(answer.size() - 1);
		return false;
	}
}
