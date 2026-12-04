package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA39 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			Data[] datas = IntStream.range(0, n).mapToObj(i -> new Data(scanner.nextInt(), scanner.nextInt()))
					.sorted((x, y) -> Integer.compare(x.r, y.r)).toArray(Data[]::new);
			int now = 0, answer = 0;
			for (Data data : datas) {
				if (data.l >= now) {
					now = data.r;
					answer++;
				}
			}
			System.out.println(answer);
		}
	}

	/**
	 * l,rを格納するクラス
	 */
	private static class Data {
		int l, r;

		Data(int l, int r) {
			this.l = l;
			this.r = r;
		}
	}
}
