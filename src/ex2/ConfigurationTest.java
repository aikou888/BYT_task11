package ex2;

import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class ConfigurationTest {

	@Test
	public void testGoodInput() throws IOException, ConfigurationException {
		String data = "interval = 10\nduration = 100\ndeparture = 200\n";

		Configuration config = new Configuration();
		config.load(parseProperties(data));

		assertEquals(10, config.getInterval());
		assertEquals(100, config.getDuration());
		assertEquals(200, config.getDeparture());
	}

	@Test
	public void testNegativeValues() throws IOException {
		assertInvalidConfiguration("interval = -10\nduration = 100\ndeparture = 200\n");
		assertInvalidConfiguration("interval = 10\nduration = -100\ndeparture = 200\n");
		assertInvalidConfiguration("interval = 10\nduration = 100\ndeparture = -200\n");
	}

	@Test
	public void testInvalidDuration() throws IOException {
		assertInvalidConfiguration("interval = 10\nduration = 99\ndeparture = 200\n");
	}

	@Test
	public void testInvalidDeparture() throws IOException {
		assertInvalidConfiguration("interval = 10\nduration = 100\ndeparture = 199\n");
	}

	@Test
	public void testMissingProperty() throws IOException {
		assertInvalidConfiguration("duration = 100\ndeparture = 200\n");
	}

	@Test
	public void testNonNumericProperty() throws IOException {
		assertInvalidConfiguration("interval = abc\nduration = 100\ndeparture = 200\n");
	}

	private void assertInvalidConfiguration(String data) throws IOException {
		Configuration config = new Configuration();
		try {
			config.load(parseProperties(data));
			fail("Expected ConfigurationException to be thrown");
		} catch (ConfigurationException expected) {
			// Expected exception
		}
	}

	private Properties parseProperties(String data) throws IOException {
		Properties properties = new Properties();
		try (InputStream stream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8))) {
			properties.load(stream);
		}
		return properties;
	}
}
