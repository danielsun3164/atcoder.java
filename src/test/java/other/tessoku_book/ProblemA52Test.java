package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA52Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "1 taro\n" + "1 hanako\n" + "2\n" + "3\n" + "2", "taro" + LF + "hanako");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A52");
	}
}
