package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA13 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long[] a = IntStream.range(0, n).mapToLong(i -> scanner.nextLong()).toArray();
			Queue<Long> que = new ArrayDeque<>();
			System.out.println(IntStream.range(0, n).mapToLong(i -> {
				while (!que.isEmpty() && (que.peek() < a[i] - k)) {
					que.poll();
				}
				que.add(a[i]);
				return que.size() - 1;
			}).sum());
		}
	}
}
