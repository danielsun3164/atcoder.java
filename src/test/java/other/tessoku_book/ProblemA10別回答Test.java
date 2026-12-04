package other.tessoku_book;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemA10別回答Test extends TestBase {

	@Test
	void case1() {
		check("7\n" + "1 2 5 5 2 3 1\n" + "2\n" + "3 5\n" + "4 6", "3" + LF + "5");
	}
}
