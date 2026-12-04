package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB44Test extends TestBase {

	@Test
	void case1() {
		check("3\n" + "1 2 3\n" + "4 5 6\n" + "7 8 9\n" + "7\n" + "2 2 1\n" + "1 1 2\n" + "2 2 1\n" + "2 1 3\n"
				+ "1 2 3\n" + "2 2 3\n" + "2 3 2", "4" + LF + "1" + LF + "6" + LF + "9" + LF + "2");
	}

	@Test
	void case2() {
		check("2\n" + "8 16\n" + "32 64\n" + "3\n" + "2 2 1\n" + "1 1 2\n" + "2 2 1", "32" + LF + "8");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B44");
	}
}
