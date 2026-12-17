package abc.abc001_050.abc030;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	ProblemBTest() {
		TOLERANCE = 0.0001d;
	}

	@Test
	void case1() {
		check("15 0", 90d);
	}

	@Test
	void case2() {
		check("3 17", 3.5d);
	}

	@Test
	void case3() {
		check("0 0", 0d);
	}

	@Test
	void case4() {
		check("6 0", 180d);
	}

	@Test
	void case5() {
		check("23 59", 5.5d);
	}
}
