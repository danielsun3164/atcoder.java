package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB43Test extends TestBase {

	@Test
	void case1() {
		check("4 6\n" + "1 4 1 4 2 1", "3" + LF + "5" + LF + "6" + LF + "4");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B43");
	}
}
