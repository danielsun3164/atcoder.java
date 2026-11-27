package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA75Test extends TestBase {

	@Test
	void case1() {
		check("4\n" + "20 70\n" + "30 50\n" + "30 100\n" + "20 60", "4");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A75");
	}
}
