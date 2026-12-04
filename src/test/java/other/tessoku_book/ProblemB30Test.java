package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB30Test extends TestBase {

	@Test
	void case1() {
		check("1 2", "1");
	}

	@Test
	void case2() {
		check("5 10", "715");
	}

	@Test
	void case3() {
		check("869 120", "223713395");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B30");
	}
}
