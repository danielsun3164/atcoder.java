package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB51 {

	/** カッコ開始 */
	private static final char START = '(';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			char[] s = scanner.next().toCharArray();
			int n = s.length;
			Deque<Integer> que = new ArrayDeque<>();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			IntStream.range(0, n).forEach(i -> {
				if (START == s[i]) {
					que.addFirst(i + 1);
				} else {
					sb.append(que.poll()).append(" ").append(i + 1).append(System.lineSeparator());
				}
			});
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
