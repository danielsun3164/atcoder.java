package awc.awc0001_0050.awc0001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	@Test
	void case1() {
		check("5 10 2\n" + "8 3\n" + "5 4\n" + "10 5\n" + "3 2\n" + "7 3", "21");
	}

	@Test
	void case2() {
		check("4 5 1\n" + "100 2\n" + "200 3\n" + "150 2\n" + "50 1", "350");
	}

	@Test
	void case3() {
		check("10 50 3\n" + "1000000000 10\n" + "500000000 8\n" + "800000000 12\n" + "300000000 5\n" + "600000000 15\n"
				+ "900000000 20\n" + "400000000 7\n" + "700000000 11\n" + "200000000 6\n" + "550000000 9",
				"3450000000");
	}
}
