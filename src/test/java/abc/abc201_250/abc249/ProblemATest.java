package abc.abc201_250.abc249;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemATest extends TestBase {

	@Test
	void case1() {
		check("4 3 3 6 2 5 10", "Takahashi");
	}

	@Test
	void case2() {
		check("3 1 4 1 5 9 2", "Aoki");
	}

	@Test
	void case3() {
		check("1 1 1 1 1 1 1", "Draw");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc249/A");
	}
}
