package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA70 {

	/** ON */
	private static final int ON = 1;

	private static int[] x, y, z;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray();
			x = new int[m];
			y = new int[m];
			z = new int[m];
			IntStream.range(0, m).forEach(i -> {
				x[i] = scanner.nextInt() - 1;
				y[i] = scanner.nextInt() - 1;
				z[i] = scanner.nextInt() - 1;
			});
			int p = 1 << n;
			@SuppressWarnings("unchecked")
			List<Integer>[] edges = new List[p];
			IntStream.range(0, p).forEach(i -> edges[i] = new ArrayList<>());
			IntStream.range(0, p).forEach(i -> IntStream.range(0, m).forEach(j -> edges[i].add(getNext(n, i, j))));
			int start = IntStream.range(0, n).filter(i -> ON == a[i]).reduce(0, (s, i) -> s | 1 << i);
			int goal = p - 1;
			int[] dist = new int[p];
			Arrays.fill(dist, -1);
			Queue<Integer> que = new ArrayDeque<>();
			dist[start] = 0;
			que.add(start);
			while (!que.isEmpty()) {
				int now = que.poll();
				edges[now].stream().filter(next -> -1 == dist[next]).forEach(next -> {
					dist[next] = dist[now] + 1;
					que.add(next);
				});
			}
			System.out.println(dist[goal]);
		}
	}

	/**
	 * index番目の操作後の状態の2進数を計算する
	 *
	 * @param n     ランプの数
	 * @param now   現在の状態を表す2進数
	 * @param index
	 * @return index番目の操作後の状態の2進数
	 */
	private static int getNext(int n, int now, int index) {
		int[] state = new int[n];
		IntStream.range(0, n).forEach(i -> state[i] = 1 & (now >> i));
		state[x[index]] = 1 - state[x[index]];
		state[y[index]] = 1 - state[y[index]];
		state[z[index]] = 1 - state[z[index]];
		return IntStream.range(0, n).filter(i -> ON == state[i]).reduce(0, (s, i) -> s | (1 << i));
	}
}
