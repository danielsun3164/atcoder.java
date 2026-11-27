package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA43Test extends TestBase {

	@Test
	void case1() {
		check("3 100\n" + "20 E\n" + "50 E\n" + "70 W", "80");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A43");
	}
}
