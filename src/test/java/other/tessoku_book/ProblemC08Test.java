package other.tessoku_book;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemC08Test extends TestBase {

	@Test
	void case1() {
		check("3\n" + "2649 2\n" + "4749 2\n" + "2749 3", "4649");
	}

	@Test
	void case2() {
		check("2\n" + "1234 3\n" + "8894 2", "Can't Solve");
	}

	@Test
	void case3() {
		check("2\n" + "1234 3\n" + "8894 1", "8894");
	}
}
