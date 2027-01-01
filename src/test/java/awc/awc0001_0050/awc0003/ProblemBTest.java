package awc.awc0001_0050.awc0003;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	@Test
	void case1() {
		check("4\n" + "N S\n" + "S N\n" + "N N\n" + "S S", "2");
	}

	@Test
	void case2() {
		check("2\n" + "N N\n" + "N S", "1");
	}

	@Test
	void case3() {
		check("10\n" + "S S\n" + "S N\n" + "N S\n" + "S S\n" + "S N\n" + "N N\n" + "N S\n" + "S S\n" + "S N\n" + "N N",
				"9");
	}
}
