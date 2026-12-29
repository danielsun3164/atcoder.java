package awc.awc0001_0050.awc0002;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemATest extends TestBase {

	@Test
	void case1() {
		check("5 3\n" + "1 4 3 2 3", "3");
	}

	@Test
	void case2() {
		check("7 100\n" + "50 200 100 100 300 100 400", "3");
	}

	@Test
	void case3() {
		check("10 999999999\n" + "1 1000000000 500000000 123456789 999999999 999999999 777777777 888888888 999999999 1",
				"5");
	}

	@Test
	void case4() {
		check("5 5\n" + "1 4 3 2 3", "-1");
	}
}
