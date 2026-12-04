package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA39Test extends TestBase {

	@Test
	void case1() {
		check("3\n" + "123 86399\n" + "1 86400\n" + "86399 86400", "2");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A39");
	}
}
