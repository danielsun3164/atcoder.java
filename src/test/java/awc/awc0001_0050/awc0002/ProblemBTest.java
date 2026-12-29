package awc.awc0001_0050.awc0002;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	@Test
	void case1() {
		check("5 3 10\n" + "8 12 5 15 7\n" + "1 3 4", "2 13");
	}

	@Test
	void case2() {
		check("8 5 20\n" + "25 18 30 12 8 22 15 19\n" + "2 4 5 6 8", "4 57");
	}

	@Test
	void case3() {
		check("15 7 100\n" + "150 80 95 200 45 120 75 180 90 60 110 55 130 85 70\n" + "3 5 7 9 10 12 14", "7 505");
	}
}
