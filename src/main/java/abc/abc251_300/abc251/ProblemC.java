package abc.abc251_300.abc251;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ProblemC {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int max = Integer.MIN_VALUE, answer = 0;
			Set<String> set = new HashSet<>();
			for (int i = 0; i < n; i++) {
				String s = scanner.next();
				int t = scanner.nextInt();
				if (!set.contains(s)) {
					set.add(s);
					if (t > max) {
						max = t;
						answer = i;
					}
				}
			}
			System.out.println(answer + 1);
		}
	}
}
