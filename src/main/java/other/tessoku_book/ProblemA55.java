package other.tessoku_book;

import java.util.NavigableSet;
import java.util.Scanner;
import java.util.TreeSet;

public class ProblemA55 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int q = scanner.nextInt();
			NavigableSet<Integer> set = new TreeSet<>();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int t = scanner.nextInt(), x = scanner.nextInt();
				if (1 == t) {
					set.add(x);
				} else if (2 == t) {
					set.remove(x);
				} else {
					Integer ceiling = set.ceiling(x);
					sb.append((null == ceiling) ? -1 : ceiling).append(System.lineSeparator());
				}
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
