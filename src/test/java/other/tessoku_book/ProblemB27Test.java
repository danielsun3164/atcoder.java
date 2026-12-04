package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB27Test extends TestBase {

	@Test
	void case1() {
		check("25 30", "150");
	}

	@Test
	void case2() {
		check("998244353 998244853", "996492287418565109");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B27");
	}
}
