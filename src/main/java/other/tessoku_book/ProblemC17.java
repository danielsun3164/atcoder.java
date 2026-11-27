package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ProblemC17 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int q = scanner.nextInt();
			Deque<String> que1 = new ArrayDeque<>(), que2 = new ArrayDeque<>();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				String t = scanner.next();
				switch (t) {
				case "A" -> que2.addLast(scanner.next());
				case "B" -> que2.addFirst(scanner.next());
				case "C" -> que1.pollFirst();
				case "D" -> sb.append(que1.peekFirst()).append(System.lineSeparator());
				}
				while (que2.size() > que1.size()) {
					que1.addLast(que2.pollFirst());
				}
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
