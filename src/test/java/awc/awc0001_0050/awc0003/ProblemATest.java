package awc.awc0001_0050.awc0003;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemATest extends TestBase {

	@Test
	void case1() {
		check("3 100\n" + "10 5\n" + "20 10\n" + "5 30", "2");
	}

	@Test
	void case2() {
		check("5 500\n" + "15 40\n" + "8 100\n" + "50 20\n" + "30 15\n" + "25 25", "4");
	}
}
