package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA23Test extends TestBase {

	@Test
	void case1() {
		check("3 4\n" + "0 0 1\n" + "0 1 0\n" + "1 0 0\n" + "1 1 0", "2");
	}

	@Test
	void case2() {
		check("10 2\n" + "1 1 1 1 0 0 0 0 0 0\n" + "0 0 0 0 1 1 1 1 0 0", "-1");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A23");
	}
}
