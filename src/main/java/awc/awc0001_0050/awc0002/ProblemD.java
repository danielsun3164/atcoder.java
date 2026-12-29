package awc.awc0001_0050.awc0002;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemD {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			int[] c = IntStream.range(0, n).map(_ -> scanner.nextInt()).sorted().toArray(),
					r = IntStream.range(0, m).map(_ -> scanner.nextInt()).sorted().toArray();
			int answer = 0, ic = 0, ir = 0;
			while ((ic < n) && (ir < m)) {
				while ((ir < m) && (r[ir] < c[ic])) {
					ir++;
				}
				if (ir < m) {
					ir++;
					answer++;
				}
				ic++;
			}
			System.out.println(answer);
		}
	}
}
