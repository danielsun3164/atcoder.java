package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC15Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "0\n" + "0 4\n" + "1 2\n" + "3 7\n" + "5 9\n" + "7 8",
				"2" + LF + "3" + LF + "3" + LF + "2" + LF + "3");
	}

	@Test
	void case2() {
		check("9\n" + "1000\n" + "0 1000\n" + "1000 2000\n" + "2000 3000\n" + "3000 4000\n" + "4000 5000\n"
				+ "5000 6000\n" + "6000 7000\n" + "7000 8000\n" + "8000 9000",
				"5" + LF + "4" + LF + "5" + LF + "4" + LF + "5" + LF + "4" + LF + "5" + LF + "4" + LF + "5");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C15");
	}
}
