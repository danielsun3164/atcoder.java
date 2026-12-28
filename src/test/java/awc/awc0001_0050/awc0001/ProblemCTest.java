package awc.awc0001_0050.awc0001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	@Test
	void case1() {
		check("5 2\n" + "100 250 300 150 200", "450");
	}

	@Test
	void case2() {
		check("7 3\n" + "500 1200 800 300 950 1100 450", "2050");
	}

	@Test
	void case3() {
		check("10 4\n"
				+ "1000000000 999999999 500000000 750000000 250000000 800000000 600000000 400000000 350000000 900000000",
				"2850000000");
	}
}
