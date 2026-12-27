package abc.abc201_250.abc250;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/10585 の実装
 */
public class ProblemG別回答2 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			Queue<Long> que = new PriorityQueue<>();
			System.out.println(IntStream.range(0, n).mapToLong(_ -> {
				long p = scanner.nextLong();
				que.add(p);
				que.add(p);
				return p - que.poll();
			}).sum());
		}
	}
}
