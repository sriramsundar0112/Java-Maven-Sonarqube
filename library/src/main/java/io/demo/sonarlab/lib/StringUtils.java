
package io.demo.sonarlab.lib;

public class StringUtils {
    // Intentional: duplicate code and naive null handling
    public static boolean isBlank(String s) {
        if (s == null) return true; // risky null checks elsewhere
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (!Character.isWhitespace(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String repeat(String s, int times) {
        if (times < 0) throw new IllegalArgumentException("times");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(s); // potential NPE
        }
        return sb.toString();
    }
}
