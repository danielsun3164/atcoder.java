package other.math_and_algorithm;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class Problem026Test extends TestBase {

	Problem026Test() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("5", 11.416666666667d);
	}
}
