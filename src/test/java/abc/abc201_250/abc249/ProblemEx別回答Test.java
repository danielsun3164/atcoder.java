package abc.abc201_250.abc249;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemEx別回答Test extends TestBase {

	@Test
	void case1() {
		check("2\n" + "1 2", "4");
	}

	@Test
	void case2() {
		check("3\n" + "1 1 1", "0");
	}

	@Test
	void case3() {
		check("10\n" + "3 1 4 1 5 9 2 6 5 3", "900221128");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc249/Ex");
	}
}
