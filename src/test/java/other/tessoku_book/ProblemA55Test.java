package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA55Test extends TestBase {

	@Test
	void case1() {
		check("3\n" + "1 77\n" + "3 40\n" + "3 80", "77" + LF + "-1");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A55");
	}
}
