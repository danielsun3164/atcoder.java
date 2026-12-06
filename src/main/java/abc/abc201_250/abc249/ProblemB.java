package abc.abc201_250.abc249;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ProblemB {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			char[] s = scanner.next().toCharArray();
			int n = s.length;
			Set<Character> set = new HashSet<>();
			boolean hasBig = false, hasSmall = false;
			for (char c : s) {
				if ((c >= 'A') && (c <= 'Z')) {
					hasBig = true;
				} else if ((c >= 'a') && (c <= 'z')) {
					hasSmall = true;
				}
				set.add(c);
			}
			System.out.println((hasBig && hasSmall && (set.size() == n)) ? "Yes" : "No");
		}
	}
}
