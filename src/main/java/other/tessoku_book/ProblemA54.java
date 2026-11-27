package other.tessoku_book;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProblemA54 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int q = scanner.nextInt();
			Map<String, Integer> map = new HashMap<>();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int t = scanner.nextInt();
				String x = scanner.next();
				if (1 == t) {
					int y = scanner.nextInt();
					map.put(x, y);
				} else {
					sb.append(map.get(x)).append(System.lineSeparator());
				}
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
