package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB23別回答Test extends TestBase {

	ProblemB23別回答Test() {
		TOLERANCE = 1E-3d;
	}

	@Test
	void case1() {
		check("4\n" + "0 0\n" + "0 1\n" + "1 0\n" + "1 1", 4.0d);
	}

	@Test
	void case2() {
		check("7\n" + "2 5\n" + "2 3\n" + "4 1\n" + "1 1\n" + "7 2\n" + "5 3\n" + "6 5", 18.870481592668d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B23");
	}
}
