package other.tessoku_book;

import java.util.NavigableSet;
import java.util.Scanner;
import java.util.TreeSet;

public class ProblemB55 {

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
					if (set.isEmpty()) {
						sb.append(-1);
					} else {
						Integer ceiling = set.ceiling(x), floor = set.floor(x);
						sb.append(Math.min((null == ceiling) ? Integer.MAX_VALUE : ceiling - x,
								(null == floor) ? Integer.MAX_VALUE : x - floor));
					}
					sb.append(System.lineSeparator());
				}
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
