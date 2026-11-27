package other.tessoku_book;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ProblemB41 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int x = scanner.nextInt(), y = scanner.nextInt();
			List<Data> answer = new ArrayList<>();
			if (!((1 == x) && (1 == y))) {
				answer.add(new Data(x, y));
				while ((x >= 1) && (y >= 1)) {
					if (x > y) {
						x -= y;
					} else {
						y -= x;
					}
					answer.add(new Data(x, y));
				}
				while ((answer.get(answer.size() - 1).x <= 1) && (answer.get(answer.size() - 1).y <= 1)) {
					answer.remove(answer.size() - 1);
				}
				Collections.reverse(answer);
			}
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			sb.append(answer.size()).append(System.lineSeparator());
			answer.forEach(data -> sb.append(data.toString()).append(System.lineSeparator()));
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * x,yを格納するクラス
	 */
	private static class Data {
		int x, y;

		Data(int x, int y) {
			this.x = x;
			this.y = y;
		}

		@Override
		public String toString() {
			return x + " " + y;
		}
	}
}
