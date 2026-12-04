package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC13Test extends TestBase {

	@Test
	void case1() {
		check("4 6\n" + "1 2 3 6", "2");
	}

	@Test
	void case2() {
		check("4 1\n" + "1000000008 1000000008 1000000008 1000000008", "6");
	}

	@Test
	void case3() {
		check("2 609777330\n" + "31415926535897932 384626433832795028", "1");
	}

	@Test
	void case4() {
		check("10 0\n" + "0 0 0 0 0 1 2 3 4 5", "35");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C13");
	}
}
