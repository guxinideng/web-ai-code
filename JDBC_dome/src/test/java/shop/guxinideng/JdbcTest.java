package shop.guxinideng;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcTest {
    @Test
    public void Jdbc_Test() throws ClassNotFoundException, SQLException {
        // 1. 注册驱动(新版驱动可以省略这行，写着也没问题)
        Class.forName("com.mysql.cj.jdbc.Driver");

// 2. 获取连接
        String url = "jdbc:mysql://localhost:3307/db01";   // 端口 3307，库名 db01
        String username = "javauser";                      // 不是 root
        String password = "your_password";                    // 不要照抄 1234
        Connection connection = DriverManager.getConnection(url, username, password);

// 3. 获取 SQL 语句执行对象
        Statement statement = connection.createStatement();

// 4. 执行 SQL
        int i = statement.executeUpdate("update user set age = 25 where id = 1");
        System.out.println("SQL执行完毕, 影响的记录数为: " + i);

// 5. 释放资源
        statement.close();
        connection.close();

    }
}
