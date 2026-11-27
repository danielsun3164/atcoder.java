package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA54Test extends TestBase {

	@Test
	void case1() {
		check("3\n" + "1 tanaka 49\n" + "1 suzuki 50\n" + "2 tanaka", "49");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A54");
	}
}
