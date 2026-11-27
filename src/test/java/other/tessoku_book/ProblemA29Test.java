package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA29Test extends TestBase {

	@Test
	void case1() {
		check("5 23", "871631629");
	}

	@Test
	void case2() {
		check("97 998244353", "934801994");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A29");
	}
}
