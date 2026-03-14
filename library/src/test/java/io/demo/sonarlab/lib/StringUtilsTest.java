
package io.demo.sonarlab.lib;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {
    @Test
    void blankChecks() {
        assertTrue(StringUtils.isBlank(null));
        assertTrue(StringUtils.isBlank("   "));
        assertFalse(StringUtils.isBlank("hi"));
    }

    @Test
    void repeatWorks() {
        assertEquals("aaa", StringUtils.repeat("a", 3));
    }
}
