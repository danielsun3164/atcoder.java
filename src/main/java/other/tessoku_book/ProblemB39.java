package other.tessoku_book;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB39 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), d = scanner.nextInt();
			Data[] datas = IntStream.range(0, n).mapToObj(i -> new Data(scanner.nextInt(), scanner.nextLong()))
					.sorted((a, b) -> Integer.compare(a.x, b.x)).toArray(Data[]::new);
			Queue<Long> que = new PriorityQueue<>(Collections.reverseOrder());
			long answer = 0L;
			int index = 0;
			for (int i = 1; i <= d; i++) {
				while ((index < n) && (datas[index].x <= i)) {
					que.add(datas[index++].y);
				}
				answer += que.isEmpty() ? 0L : que.poll();
			}
			System.out.println(answer);
		}
	}

	/**
	 * x,yを格納するクラス
	 */
	private static class Data {
		int x;
		long y;

		Data(int x, long y) {
			this.x = x;
			this.y = y;
		}
	}
}
