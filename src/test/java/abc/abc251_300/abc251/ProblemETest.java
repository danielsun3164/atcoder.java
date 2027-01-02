package abc.abc251_300.abc251;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemETest extends TestBase {

	@Test
	void case1() {
		check("5\n" + "2 5 3 2 5", "7");
	}

	@Test
	void case2() {
		check("20\n" + "29 27 79 27 30 4 93 89 44 88 70 75 96 3 78 39 97 12 53 62", "426");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC251/E");
	}
}
