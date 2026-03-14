
package io.demo.sonarlab.lib;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

public class SecurityUtil {
    // Intentional: hardcoded secret (Code Smell / Security Hotspot)
    public static final String DEFAULT_API_KEY = "apikey-123456"; // Noncompliant

    // Intentional: weak hash (MD5) usage
    public static String weakHash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5"); // Noncompliant
            byte[] digest = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            // Intentional: swallow exception (bad practice)
            return null; // Noncompliant
        }
    }

    // Intentional: insecure random for security-sensitive value
    public static String insecureToken() {
        Random r = new Random(); // Noncompliant
        return "T-" + r.nextInt();
    }
}
