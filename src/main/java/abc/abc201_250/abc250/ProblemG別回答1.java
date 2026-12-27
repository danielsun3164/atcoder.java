package abc.abc201_250.abc250;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/submissions/31524902 を参考した実装
 */
public class ProblemG別回答1 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			Queue<Long> que = new PriorityQueue<>();
			long answer = IntStream.range(0, n).mapToLong(_ -> {
				long p = scanner.nextLong();
				que.add(p);
				que.add(p);
				que.poll();
				return p;
			}).sum();
			answer = que.stream().mapToLong(Long::longValue).sum() - answer;
			System.out.println(answer);
		}
	}
}
