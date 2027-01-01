package awc.awc0001_0050.awc0003;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	@Test
	void case1() {
		check("3 2\n" + "100 80\n" + "200 150\n" + "300 250", "500");
	}

	@Test
	void case2() {
		check("5 3\n" + "1000 500\n" + "800 800\n" + "600 400\n" + "900 700\n" + "1200 300", "2900");
	}

	@Test
	void case3() {
		check("7 4\n" + "500000000 100000000\n" + "300000000 250000000\n" + "800000000 200000000\n"
				+ "150000000 150000000\n" + "600000000 350000000\n" + "400000000 100000000\n" + "700000000 650000000",
				"1900000000");
	}
}
