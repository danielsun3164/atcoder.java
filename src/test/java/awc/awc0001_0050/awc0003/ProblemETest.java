package awc.awc0001_0050.awc0003;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemETest extends TestBase {

	@Test
	void case1() {
		check("3 2\n" + "3 5 2\n" + "6 4", "No");
	}

	@Test
	void case2() {
		check("4 2\n" + "10 20 30 40\n" + "50 50", "Yes");
	}

	@Test
	void case3() {
		check("8 3\n" + "15 25 30 10 20 35 5 40\n" + "80 60 50", "Yes");
	}
}
