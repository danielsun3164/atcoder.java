package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA02Test extends TestBase {

	@Test
	void case1() {
		check("5 40\n" + "10 20 30 40 50", "Yes");
	}

	@Test
	void case2() {
		check("6 28\n" + "30 10 40 10 50 90", "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A02");
	}
}
