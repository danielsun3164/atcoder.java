package other.math_and_algorithm;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class Problem071Test extends TestBase {

	Problem071Test() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("2\n" + "1 3 3\n" + "3 1 3", 1.5d);
	}
}
