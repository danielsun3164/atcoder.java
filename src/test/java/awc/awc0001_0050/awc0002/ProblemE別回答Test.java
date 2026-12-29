package awc.awc0001_0050.awc0002;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemE別回答Test extends TestBase {

	@Test
	void case1() {
		check("4 10\n" + "2 3 5 7", "2");
	}

	@Test
	void case2() {
		check("6 15\n" + "1 2 4 5 8 10", "4");
	}

	@Test
	void case3() {
		check("10 1000000000000\n"
				+ "100000000000 200000000000 300000000000 400000000000 500000000000 600000000000 700000000000 800000000000 900000000000 1000000000000",
				"10");
	}
}
