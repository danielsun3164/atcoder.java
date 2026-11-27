package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA35Test extends TestBase {

	@Test
	void case1() {
		check("4\n" + "20 10 30 40", "30");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A35");
	}
}
