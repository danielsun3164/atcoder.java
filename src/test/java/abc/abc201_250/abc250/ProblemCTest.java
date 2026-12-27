package abc.abc201_250.abc250;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	@Test
	void case1() {
		check("5 5\n" + "1\n" + "2\n" + "3\n" + "4\n" + "5", "1 2 3 5 4");
	}

	@Test
	void case2() {
		check("7 7\n" + "7\n" + "7\n" + "7\n" + "7\n" + "7\n" + "7\n" + "7", "1 2 3 4 5 7 6");
	}

	@Test
	void case3() {
		check("10 6\n" + "1\n" + "5\n" + "2\n" + "9\n" + "6\n" + "6", "1 2 3 4 5 7 6 8 10 9");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc250/C");
	}
}
