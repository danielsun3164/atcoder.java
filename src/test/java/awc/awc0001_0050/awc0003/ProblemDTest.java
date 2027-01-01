package awc.awc0001_0050.awc0003;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	@Test
	void case1() {
		check("5 2 10\n" + "3 5 4 2 6", "6");
	}

	@Test
	void case2() {
		check("8 3 15\n" + "2 4 6 3 5 7 1 8", "17");
	}

	@Test
	void case3() {
		check("10 4 1000000000000\n"
				+ "500000000 600000000 400000000 300000000 700000000 200000000 800000000 100000000 900000000 550000000",
				"0");
	}
}
