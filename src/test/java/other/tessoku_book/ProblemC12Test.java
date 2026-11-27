package other.tessoku_book;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemC12Test extends TestBase {

	@Test
	void case1() {
		check("6 4 3\n" + "3 4\n" + "3 5\n" + "2 5\n" + "1 6", "3");
	}

	@Test
	void case2() {
		check("4 6 1\n" + "1 2\n" + "1 3\n" + "1 4\n" + "2 3\n" + "2 4\n" + "3 4", "6");
	}

	@Test
	void case3() {
		check("10 4 10\n" + "1 3\n" + "2 4\n" + "2 3\n" + "1 4", "0");
	}
}
