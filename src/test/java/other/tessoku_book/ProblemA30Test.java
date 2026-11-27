package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA30Test extends TestBase {

	@Test
	void case1() {
		check("4 2", "6");
	}

	@Test
	void case2() {
		check("77777 44444", "409085577");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A30");
	}
}
