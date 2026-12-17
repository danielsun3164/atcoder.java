package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB12Test extends TestBase {

	ProblemB12Test() {
		TOLERANCE = 1E-3d;
	}

	@Test
	void case1() {
		check("2", 1.0d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B12");
	}
}
