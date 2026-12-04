package other.tessoku_book;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemA08Test extends TestBase {

	@Test
	void case1() {
		check("5 5\n" + "2 0 0 5 1\n" + "1 0 3 0 0\n" + "0 8 5 0 2\n" + "4 1 0 0 6\n" + "0 9 2 7 0\n" + "2\n"
				+ "2 2 4 5\n" + "1 1 5 5", "25" + LF + "56");
	}
}
