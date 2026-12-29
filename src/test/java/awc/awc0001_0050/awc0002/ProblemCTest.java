package awc.awc0001_0050.awc0002;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	@Test
	void case1() {
		check("3 10\n" + "2 3\n" + "5 2\n" + "8 1", "3");
	}

	@Test
	void case2() {
		check("4 100\n" + "100 5\n" + "90 10\n" + "95 3\n" + "80 4", "5");
	}

	@Test
	void case3() {
		check("5 1000000000\n" + "1 1\n" + "500000000 100000000\n" + "999999999 1\n" + "100000000 300000000\n"
				+ "250000000 250000000", "999999999");
	}
}
