package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB24 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			Data[] data = IntStream.range(0, n).mapToObj(i -> new Data(scanner.nextInt(), scanner.nextInt()))
					.sorted((c, d) -> (c.x == d.x) ? Integer.compare(d.y, c.y) : Integer.compare(c.x, d.x))
					.toArray(Data[]::new);
			List<Integer> list = new ArrayList<>();
			Arrays.stream(data).forEach(di -> {
				int index = Collections.binarySearch(list, di.y);
				index = (index < 0) ? ~index : index;
				if (index == list.size()) {
					list.add(di.y);
				} else {
					list.set(index, di.y);
				}
			});
			System.out.println(list.size());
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
	}
}
