package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC07Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "300 100 400 100 500\n" + "3\n" + "500\n" + "250\n" + "40", "3" + LF + "2" + LF + "0");
	}

	@Test
	void case2() {
		check("10\n" + "100 100 100 100 100 100 100 100 100 100\n" + "11\n" + "90\n" + "190\n" + "290\n" + "390\n"
				+ "490\n" + "590\n" + "690\n" + "790\n" + "890\n" + "990\n" + "100000000",
				"0" + LF + "1" + LF + "2" + LF + "3" + LF + "4" + LF + "5" + LF + "6" + LF + "7" + LF + "8" + LF + "9"
						+ LF + "10");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C07");
	}
}
