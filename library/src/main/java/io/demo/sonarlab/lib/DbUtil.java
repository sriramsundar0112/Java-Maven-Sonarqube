
package io.demo.sonarlab.lib;

import java.sql.*;

public class DbUtil {
    // Intentional: resource management and SQL concatenation issues.
    public String findUserPassword(Connection conn, String username) throws SQLException {
        Statement st = null;
        ResultSet rs = null;
        try {
            st = conn.createStatement();
            // Noncompliant: potential SQL injection via string concatenation
            rs = st.executeQuery("SELECT password FROM users WHERE username='" + username + "'");
            if (rs.next()) {
                return rs.getString(1);
            }
            return null;
        } finally {
            // Intentional: not using try-with-resources; also null-checks missing originally
            try { if (rs != null) rs.close(); } catch (SQLException ignore) {}
            try { if (st != null) st.close(); } catch (SQLException ignore) {}
        }
    }
}
