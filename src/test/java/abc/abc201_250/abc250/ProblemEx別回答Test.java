package abc.abc201_250.abc250;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemEx別回答Test extends TestBase {

	@Test
	void case1() {
		check("6 6 3\n" + "1 4 1\n" + "4 6 4\n" + "2 5 2\n" + "3 5 3\n" + "5 6 5\n" + "1 2 15\n" + "3\n" + "2 3 4\n"
				+ "2 3 5\n" + "1 3 12", "No" + LF + "Yes" + LF + "Yes");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc250/Ex");
	}
}
