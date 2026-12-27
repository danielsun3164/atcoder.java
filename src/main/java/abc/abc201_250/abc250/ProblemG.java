package abc.abc201_250.abc250;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/3929 の実装<br/>
 * https://atcoder.jp/contests/abc250/submissions/31524902 にも参考
 */
public class ProblemG {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] p = IntStream.range(0, n).mapToLong(_ -> scanner.nextLong()).toArray();
			long answer = 0;
			Queue<Long> que = new PriorityQueue<>();
			que.add(p[0]);
			for (int i = 1; i < n; i++) {
				if (que.peek() < p[i]) {
					answer += p[i] - que.poll();
					que.add(p[i]);
				}
				que.add(p[i]);
			}
			System.out.println(answer);
		}
	}
}
