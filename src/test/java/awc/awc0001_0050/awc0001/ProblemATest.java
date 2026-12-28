package awc.awc0001_0050.awc0001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemATest extends TestBase {

	@Test
	void case1() {
		check("2", "3");
	}

	@Test
	void case2() {
		check("10", "11");
	}

	@Test
	void case3() {
		check("1000000000000000000", "1000000000000000001");
	}
}
