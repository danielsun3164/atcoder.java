package other.math_and_algorithm;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class Problem023Test extends TestBase {

	Problem023Test() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("3\n" + "1 2 3\n" + "10 20 30", 22.0d);
	}
}
