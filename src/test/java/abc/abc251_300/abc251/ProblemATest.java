package abc.abc251_300.abc251;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemATest extends TestBase {

	@Test
	void case1() {
		check("abc", "abcabc");
	}

	@Test
	void case2() {
		check("zz", "zzzzzz");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC251/A");
	}
}
