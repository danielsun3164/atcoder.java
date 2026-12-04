package other.tessoku_book;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/tessoku-book/submissions/34975000 にも参考
 */
public class ProblemC16別回答 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			int[] answer = new int[n];
			Arrays.fill(answer, 0);
			PriorityQueue<Data> queue = new PriorityQueue<>();
			IntStream.range(0, m).forEach(i -> {
				int a = scanner.nextInt() - 1, s = scanner.nextInt(), b = scanner.nextInt() - 1, t = scanner.nextInt();
				queue.add(new Data(s, a, t, b));
			});

			while (!queue.isEmpty()) {
				Data data = queue.poll();
				if (-1 == data.a) {
					answer[data.t] = Math.max(answer[data.t], data.b);
				} else {
					queue.add(new Data(data.t + k, -1, data.b, answer[data.a] + 1));
				}
			}
			System.out.println(Arrays.stream(answer).max().getAsInt());
		}
	}

	/**
	 * 時刻、出発空港、到着時刻、到着空港を表すクラス
	 */
	private static class Data implements Comparable<Data> {
		int s, a, t, b;

		Data(int s, int a, int t, int b) {
			this.s = s;
			this.a = a;
			this.t = t;
			this.b = b;
		}

		@Override
		public int compareTo(Data other) {
			int result = Integer.compare(s, other.s);
			if (result == 0) {
				result = Integer.compare(a, other.a);
			}
			if (result == 0) {
				result = Integer.compare(t, other.t);
			}
			if (result == 0) {
				result = Integer.compare(b, other.b);
			}
			return result;
		}
	}
}
