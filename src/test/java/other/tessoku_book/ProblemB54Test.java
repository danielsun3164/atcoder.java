package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB54Test extends TestBase {

	@Test
	void case1() {
		check("6\n" + "30\n" + "10\n" + "30\n" + "20\n" + "10\n" + "30", "4");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B54");
	}
}
