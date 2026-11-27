package other.tessoku_book;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class ProblemA53 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int q = scanner.nextInt();
			Queue<Integer> que = new PriorityQueue<>();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int t = scanner.nextInt();
				if (1 == t) {
					int x = scanner.nextInt();
					que.add(x);
				} else if (2 == t) {
					sb.append(que.peek()).append(System.lineSeparator());
				} else {
					que.poll();
				}
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
