package abc.abc251_300.abc251;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemEx別回答Test extends TestBase {

	@Test
	void case1() {
		check("6 3 4\n" + "2 3\n" + "5 2\n" + "1 1", "1 4 3 2");
	}

	@Test
	void case2() {
		check("1 1 1\n" + "6 1", "6");
	}

	@Test
	void case3() {
		check("111111111 9 9\n" + "0 1\n" + "1 10\n" + "2 100\n" + "3 1000\n" + "4 10000\n" + "5 100000\n"
				+ "6 1000000\n" + "0 10000000\n" + "1 100000000", "1 0 4 2 5 5 5 6 3");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC251/Ex");
	}
}
