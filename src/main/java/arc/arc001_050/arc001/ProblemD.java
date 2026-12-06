package arc.arc001_050.arc001;

/**
 * https://atcoder.jp/contests/arc001/submissions/317864 を参考に作成
 */
public class ProblemD {

	public static void main(String[] args) {
		FastScanner scanner = new FastScanner();
		int n = scanner.nextInt(), start = scanner.nextInt(), goal = scanner.nextInt();
		IntDeque lQue = new IntDeque(n + 2), rQue = new IntDeque(n + 2);
		int nowX = 0, nowY = start;
		double answer = 0.0d;
		for (int i = 0; i <= n; i++) {
			int l = scanner.nextInt(), r = scanner.nextInt();

			if (0 == i) {
				nowX = i;
				nowY = start;
				continue;
			} else if (n == i) {
				l = r = goal;
			}

			long lPoint = pack(i, l), rPoint = pack(i, r);

			while (!lQue.isEmpty()) {
				long l1 = lQue.pollFirst(), l2 = (lQue.isEmpty()) ? pack(nowX, nowY) : lQue.peekFirst();
				if (cross(y(l1) - y(l2), x(l1) - x(l2), y(lPoint) - y(l1), x(lPoint) - x(l1)) > 0) {
					lQue.addFirst(l1);
					break;
				}
			}
			lQue.addFirst(lPoint);

			while (!rQue.isEmpty()) {
				long r1 = rQue.pollFirst(), r2 = (rQue.isEmpty()) ? pack(nowX, nowY) : rQue.peekFirst();
				if (cross(y(r1) - y(r2), x(r1) - x(r2), y(rPoint) - y(r1), x(rPoint) - x(r1)) < 0) {
					rQue.addFirst(r1);
					break;
				}
			}
			rQue.addFirst(rPoint);

			while ((!lQue.isEmpty()) && (!rQue.isEmpty())) {
				long l1 = lQue.peekLast(), r1 = rQue.peekLast();
				if (cross(y(r1) - nowY, x(r1) - nowX, y(l1) - nowY, x(l1) - nowX) > 0) {
					break;
				}

				if (x(l1) < x(r1)) {
					answer += Math.hypot(y(l1) - nowY, x(l1) - nowX);
					long p = lQue.pollLast();
					nowX = x(p);
					nowY = y(p);
				} else {
					answer += Math.hypot(y(r1) - nowY, x(r1) - nowX);
					long p = rQue.pollLast();
					nowX = x(p);
					nowY = y(p);
				}
			}
		}
		System.out.println(answer);
	}

	/**
	 * int型のx,y座標をlong型へ格納する
	 *
	 * @param x
	 * @param y
	 * @return x,y座標を格納するlong型
	 */
	private static long pack(int x, int y) {
		return ((long) x << 32) | (y & 0xffffffffL);
	}

	/**
	 * x,y座標を格納するlong型からx座標を取得する
	 *
	 * @param p x,y座標を格納するlong型
	 * @return x座標
	 */
	private static int x(long p) {
		return (int) (p >> 32);
	}

	/**
	 * x,y座標を格納するlong型からy座標を取得する
	 *
	 * @param p x,y座標を格納するlong型
	 * @return y座標
	 */
	private static int y(long p) {
		return (int) p;
	}

	/**
	 * 2つのベクトルの外積を計算する
	 *
	 * @param xa
	 * @param ya
	 * @param xb
	 * @param yb
	 * @return 2つのベクトルの外積
	 */
	private static long cross(long xa, long ya, long xb, long yb) {
		return xa * yb - xb * ya;
	}

	/**
	 * 配列を使った両端キュー（メモリ使用量オーバー対応）
	 */
	private static class IntDeque {
		private final long[] data;
		private int head, size;

		IntDeque(int capacity) {
			data = new long[capacity];
		}

		boolean isEmpty() {
			return size == 0;
		}

		void addFirst(long value) {
			head = (head - 1 + data.length) % data.length;
			data[head] = value;
			size++;
		}

		long pollFirst() {
			long value = data[head];
			head = (head + 1) % data.length;
			size--;
			return value;
		}

		long peekFirst() {
			return data[head];
		}

		long peekLast() {
			return data[(head + size - 1) % data.length];
		}

		long pollLast() {
			int index = (head + size - 1) % data.length;
			long value = data[index];
			size--;
			return value;
		}
	}

	/**
	 * 軽量な整数入力（メモリ使用量オーバー対応）
	 */
	private static class FastScanner {
		private final byte[] buffer = new byte[1 << 16];
		private int ptr, len;

		private int read() {
			if (ptr >= len) {
				try {
					len = System.in.read(buffer);
					ptr = 0;
				} catch (java.io.IOException e) {
					throw new RuntimeException(e);
				}
				if (len <= 0) {
					return -1;
				}
			}
			return buffer[ptr++];
		}

		int nextInt() {
			int c;
			do {
				c = read();
			} while (c <= ' ' && c != -1);

			int sign = 1;
			if (c == '-') {
				sign = -1;
				c = read();
			}

			int value = 0;
			while (c > ' ') {
				value = value * 10 + c - '0';
				c = read();
			}
			return value * sign;
		}
	}
}
