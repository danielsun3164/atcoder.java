package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA60別回答Test extends TestBase {

	@Test
	void case1() {
		check("6\n" + "6 2 5 3 1 4", "-1 1 1 3 4 3");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A60");
	}
}
