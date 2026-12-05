# Exp11 - MySQL JDBC Connectivity

## Program

### `src/exp11/prgm11.java`

```java
/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package exp11;
import java.sql.*;
import java.util.Scanner;

public class prgm11 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Database URL: ");
		String url = sc.nextLine().trim();

		System.out.print("Enter Username: ");
		String user = sc.nextLine().trim();

		System.out.print("Enter Password: ");
		String pass = sc.nextLine();

		String query = "DELETE FROM students WHERE id= 100";

		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url, user, pass);
			System.out.println("\nDatabase successfully connected");

			stmt = con.createStatement();

			try {
				rs = stmt.executeQuery(query);
				while (rs.next()) {
					System.out.println("Name: " + rs.getString("name"));
					System.out.println("ID: " + rs.getInt("id"));
					System.out.println("Dep: " + rs.getString("department"));
				}
			} catch (SQLSyntaxErrorException e) {
				if (e.getErrorCode() == 1146) {
					System.out.println("Table does not exist.");
				} else {
					System.out.println("SQLSyntaxErrorException: " + e.getMessage());
				}
			} catch (SQLException e) {
				System.out.println(e.getClass().getName());
				System.out.println(e.getMessage());
			} finally {
				try {
					if (rs != null) rs.close();
					if (stmt != null) stmt.close();
					if (con != null) con.close();
				} catch (SQLException e) {
					System.out.println("Error closing resources: " + e.getMessage());
				}
			}

		} catch (SQLException e) {
			String msg = e.getMessage() != null ? e.getMessage() : "";
			int code = e.getErrorCode();

			if (code == 1044) {
				System.out.println("Access denied for this user");
			} else if (code == 1045 || msg.contains("Access denied")) {
				if (!user.equals("root")) {
					System.out.println("Invalid username.");
				} else {
					System.out.println("Incorrect password.");
				}
			} else if (code == 1049 || msg.contains("Unknown database")) {
				System.out.println("Invalid database name.");
			} else {
				System.out.println("Database connection failed.");
			}
		} catch (ClassNotFoundException e) {
			System.out.println("JDBC Driver not available.");
		}
		System.out.println("***********************");
		System.out.println("VISHAL K ");
		System.out.println("2117250020514");
		System.out.println("***********************");
		sc.close();
	}
}
```

## Output

**Output 1**

![Output 1](output/1.png)

**Output 2**

![Output 2](output/2.png)

**Output 3**

![Output 3](output/3.png)

**Output 4**

![Output 4](output/4.png)

**Output 5**

![Output 5](output/5.png)

**Output 6**

![Output 6](output/6.png)

**Output 7**

![Output 7](output/7.png)

**Output 8**

![Output 8](output/8.png)

**Output 9**

![Output 9](output/9.png)

**Output 10**

![Output 10](output/10.png)
