package abc.abc201_250.abc249;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	@Test
	void case1() {
		check("AtCoder", "Yes");
	}

	@Test
	void case2() {
		check("Aa", "Yes");
	}

	@Test
	void case3() {
		check("atcoder", "No");
	}

	@Test
	void case4() {
		check("Perfect", "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc249/B");
	}
}
