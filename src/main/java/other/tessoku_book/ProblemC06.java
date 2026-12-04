package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC06 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			sb.append(n).append(System.lineSeparator());
			IntStream.range(1, n).forEach(i -> sb.append(i).append(" ").append(i + 1).append(System.lineSeparator()));
			sb.append(n).append(" ").append(1).append(System.lineSeparator());
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
