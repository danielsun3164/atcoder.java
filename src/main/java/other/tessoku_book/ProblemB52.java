package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class ProblemB52 {

	/** 白を表す文字 */
	private static final char WHITE = '.';
	/** 青を表す文字 */
	private static final char BLUE = '@';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), x = scanner.nextInt() - 1;
			char[] a = scanner.next().toCharArray();
			Queue<Integer> que = new ArrayDeque<>();
			que.add(x);
			a[x] = BLUE;
			while (!que.isEmpty()) {
				int now = que.poll();
				if ((now > 0) && (WHITE == a[now - 1])) {
					a[now - 1] = BLUE;
					que.add(now - 1);
				}
				if ((now < n - 1) && (WHITE == a[now + 1])) {
					a[now + 1] = BLUE;
					que.add(now + 1);
				}
			}
			System.out.println(a);
		}
	}
}
