package abc.abc251_300.abc251;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	@Test
	void case1() {
		check("2 10\n" + "1 3", "3");
	}

	@Test
	void case2() {
		check("2 1\n" + "2 3", "0");
	}

	@Test
	void case3() {
		check("4 12\n" + "3 3 3 3", "3");
	}

	@Test
	void case4() {
		check("7 251\n" + "202 20 5 1 4 2 100", "48");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC251/B");
	}
}
