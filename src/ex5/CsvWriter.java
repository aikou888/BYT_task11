package ex5;

import java.io.PrintWriter;
import java.io.Writer;
import java.util.Objects;

public class CsvWriter {
	private final PrintWriter out;
	private final CsvFormatter formatter;

	public CsvWriter() {
		this(new PrintWriter(System.out, true), new CsvFormatter());
	}

	public CsvWriter(Writer out) {
		this(new PrintWriter(Objects.requireNonNull(out, "Writer must not be null"), true), new CsvFormatter());
	}

	public CsvWriter(PrintWriter out, CsvFormatter formatter) {
		this.out = Objects.requireNonNull(out, "PrintWriter must not be null");
		this.formatter = Objects.requireNonNull(formatter, "CsvFormatter must not be null");
	}

	public void write(String[][] lines) {
		for (String[] line : lines) {
			out.println(formatter.formatLine(line));
		}
		out.flush();
	}
}