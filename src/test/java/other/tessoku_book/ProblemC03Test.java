package other.tessoku_book;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemC03Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "30\n" + "-10\n" + "20\n" + "-10\n" + "20\n" + "3\n" + "1 2\n" + "3 5\n" + "1 4",
				"1" + LF + "5" + LF + "Same");
	}
}
