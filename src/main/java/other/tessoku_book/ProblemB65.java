package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemB65 {

	// TLE対応のため、必要な変数をメンバ変数に定義
	/** 各社員の部下と上司の一覧 */
	private static List<Integer>[] edges;
	/** 回答の一覧 */
	private static int[] answer;

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), t = scanner.nextInt() - 1;
			edges = new List[n];
			IntStream.range(0, n).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(1, n).forEach(i -> {
				int a = scanner.nextInt() - 1, b = scanner.nextInt() - 1;
				edges[a].add(b);
				edges[b].add(a);
			});
			answer = new int[n];
			Arrays.fill(answer, -1);
			calc(t, -1);
			System.out.println(Arrays.stream(answer).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * 指定された社員の階級を計算する
	 *
	 * @param now  指定された社員
	 * @param prev 指定された社員の上司
	 * @return 指定された社員の階級
	 */
	private static int calc(int now, int prev) {
		if (-1 == answer[now]) {
			answer[now] = edges[now].stream().mapToInt(Integer::intValue).filter(child -> child != prev)
					.map(child -> calc(child, now)).max().orElse(-1) + 1;
		}
		return answer[now];
	}
}
