package abc.abc201_250.abc249;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc249/editorial/3789 の実装<br/>
 * https://atcoder.jp/contests/abc249/submissions/30983729 にも参考
 */
public class ProblemF {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			int[] t = new int[n + 1], y = new int[n + 1];
			t[0] = 1;
			y[0] = 0;
			IntStream.rangeClosed(1, n).forEach(i -> {
				t[i] = scanner.nextInt();
				y[i] = scanner.nextInt();
			});
			long answer = Long.MIN_VALUE, sum = 0L;
			Queue<Integer> ignore = new PriorityQueue<>(Comparator.reverseOrder());
			for (int i = n; i >= 0; i--) {
				if (1 == t[i]) {
					answer = Math.max(answer, y[i] + sum);
					k--;
				} else {
					if (y[i] >= 0) {
						sum += y[i];
					} else {
						ignore.add(y[i]);
					}
				}
				if (ignore.size() > k) {
					if (ignore.isEmpty()) {
						break;
					}
					sum += ignore.poll();
				}
			}
			System.out.println(answer);
		}
	}
}
