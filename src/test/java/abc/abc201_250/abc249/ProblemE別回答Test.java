package abc.abc201_250.abc249;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemE別回答Test extends TestBase {

	@Test
	void case1() {
		check("3 998244353", "26");
	}

	@Test
	void case2() {
		check("2 998244353", "0");
	}

	@Test
	void case3() {
		check("5 998244353", "2626");
	}

	@Test
	void case4() {
		check("3000 924844033", "607425699");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc249/E");
	}
}
