package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ProblemA51 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int q = scanner.nextInt();
			Deque<String> que = new ArrayDeque<>();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int t = scanner.nextInt();
				if (1 == t) {
					String x = scanner.next();
					que.addFirst(x);
				} else if (2 == t) {
					sb.append(que.peekFirst()).append(System.lineSeparator());
				} else {
					que.pollFirst();
				}
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
