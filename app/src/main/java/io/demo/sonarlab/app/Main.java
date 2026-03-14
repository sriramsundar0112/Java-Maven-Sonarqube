        package io.demo.sonarlab.app;
        import io.demo.sonarlab.lib.StringUtils;
        import io.demo.sonarlab.lib.SecurityUtil;
        import java.io.BufferedReader;
        import java.io.FileReader;
        import java.io.IOException;

        public class Main {
            // Intentional: mutable static state and hardcoded password
            public static String PASSWORD = "P@ssw0rd!"; // Noncompliant

            public static void main(String[] args) {
                System.out.println("SonarQube Java Lab");
                if (args.length > 0) {
                    String path = args[0];
                    readFile(path); // Potential resource leak handled badly below
                }
                System.out.println("Default API key: " + SecurityUtil.DEFAULT_API_KEY);
                System.out.println("Insecure token: " + SecurityUtil.insecureToken());
                System.out.println("MD5(hello) = " + SecurityUtil.weakHash("hello"));
                System.out.println(StringUtils.repeat("na", 2) + " Batman!");
            }

            static String readFile(String path) {
                BufferedReader br = null;
                try {
                    br = new BufferedReader(new FileReader(path));
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        sb.append(line).append("");
                    }
                    return sb.toString();
                } catch (IOException e) {
                    // Intentional: broad logging to stdout and swallowing
                    System.out.println("Failed: " + e.getMessage());
                    return null;
                } finally {
                    if (br != null) {
                        try { br.close(); } catch (IOException ignored) {}
                    }
                }
            }
        }
