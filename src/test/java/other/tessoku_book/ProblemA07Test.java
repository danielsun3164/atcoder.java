package other.tessoku_book;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemA07Test extends TestBase {

	@Test
	void case1() {
		check("8\n" + "5\n" + "2 3\n" + "3 6\n" + "5 7\n" + "3 7\n" + "1 5",
				"1" + LF + "2" + LF + "4" + LF + "3" + LF + "4" + LF + "3" + LF + "2" + LF + "0");
	}
}
