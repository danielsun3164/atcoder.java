package abc.abc251_300.abc251;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	@Test
	void case1() {
		check("3\n" + "aaa 10\n" + "bbb 20\n" + "aaa 30", "2");
	}

	@Test
	void case2() {
		check("5\n" + "aaa 9\n" + "bbb 10\n" + "ccc 10\n" + "ddd 10\n" + "bbb 11", "2");
	}

	@Test
	void case3() {
		check("10\n" + "bb 3\n" + "ba 1\n" + "aa 4\n" + "bb 1\n" + "ba 5\n" + "aa 9\n" + "aa 2\n" + "ab 6\n" + "bb 5\n"
				+ "ab 3", "8");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC251/C");
	}
}
