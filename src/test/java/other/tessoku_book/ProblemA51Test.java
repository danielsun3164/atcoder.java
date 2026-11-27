package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA51Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "1 futuremap\n" + "1 howtospeak\n" + "2\n" + "3\n" + "2", "howtospeak" + LF + "futuremap");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A51");
	}
}
