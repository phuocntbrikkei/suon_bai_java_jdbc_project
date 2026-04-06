package utils;

import org.apache.tomcat.jdbc.pool.DataSource;
import org.apache.tomcat.jdbc.pool.PoolProperties;

import java.sql.Connection;
import java.sql.SQLException;

public class MysqlPool {
    private static DataSource dataSource;

    static {
        PoolProperties p = new PoolProperties();

        // 1. Cấu hình kết nối cơ bản
        p.setUrl("jdbc:mysql://localhost:3306/hospital_db");
        p.setDriverClassName("com.mysql.cj.jdbc.Driver");
        p.setUsername("root");
        p.setPassword("");

        // 2. Cấu hình "Cái rổ" (Quy định của Pool)
        p.setInitialSize(5);        // Khi app vừa chạy, tạo sẵn 5 chiếc xe (connections)
        p.setMaxActive(20);         // Rổ được phình to tối đa 20 chiếc xe những lúc cao điểm
        p.setMaxIdle(10);           // Lúc vắng khách, giữ lại tối đa 10 chiếc để chờ, thừa thì hủy bớt
        p.setMinIdle(5);            // Lúc nào cũng chắc chắn phải có tối thiểu 5 chiếc thường trực
        p.setMaxWait(10000);        // Nếu hết xe, khách đến sau phải chờ tối đa 10 giây. Hết 10s báo lỗi

        // Khởi tạo Rổ dựa trên cấu hình
        dataSource = new DataSource();
        dataSource.setPoolProperties(p);
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

}
