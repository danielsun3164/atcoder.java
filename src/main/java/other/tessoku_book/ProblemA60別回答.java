package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA60別回答 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			Deque<Data> que = new ArrayDeque<>();
			System.out.println(IntStream.range(0, n).mapToObj(i -> {
				if (i > 0) {
					que.addLast(new Data(i, a[i - 1]));
					while (!que.isEmpty() && que.peekLast().value <= a[i]) {
						que.pollLast();
					}
				}
				return String.valueOf(que.isEmpty() ? -1 : que.peekLast().index);
			}).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * index,valueを格納するクラス
	 */
	private static class Data {
		int index, value;

		Data(int index, int value) {
			this.index = index;
			this.value = value;
		}
	}
}
