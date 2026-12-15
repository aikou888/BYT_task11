package ex5;

import org.junit.Test;

import java.io.StringWriter;

import static org.junit.Assert.assertEquals;

public class CsvWriterTest {

	@Test
	public void testWriter() {
		StringWriter output = new StringWriter();
		CsvWriter writer = new CsvWriter(output);
		String[][] lines = new String[][] {
				new String[] {},
				new String[] { "only one field" },
				new String[] { "two", "fields" },
				new String[] { "", "contents", "several words included" },
				new String[] { ",", "embedded , commas, included",
						"trailing comma," },
				new String[] { "\"", "embedded \" quotes",
						"multiple \"\"\" quotes\"\"" },
				new String[] { "mixed commas, and \"quotes\"", "simple field" } };

		writer.write(lines);

		String ls = System.lineSeparator();
		String expected = String.join(ls,
				"",
				"only one field",
				"two,fields",
				",contents,several words included",
				"\",\",\"embedded , commas, included\",\"trailing comma,\"",
				"\"\"\"\",\"embedded \"\" quotes\",\"multiple \"\"\"\"\"\" quotes\"\"\"\"\"",
				"\"mixed commas, and \"\"quotes\"\"\",simple field"
		) + ls;

		assertEquals(expected, output.toString());
	}
}