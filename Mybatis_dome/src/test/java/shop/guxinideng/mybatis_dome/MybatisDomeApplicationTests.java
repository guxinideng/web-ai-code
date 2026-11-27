package shop.guxinideng.mybatis_dome;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import shop.guxinideng.mybatis_dome.mapper.Usermapper;
import shop.guxinideng.mybatis_dome.pojo.User;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
class MybatisDomeApplicationTests {

    @Autowired
    private Usermapper usermapper;
    @Test
    void TestinsertById() {
        User user = new User();
        user.setId(5);
        user.setUsername("admin");
        user.setName("lijie");
        user.setPassword("123456");
        user.setAge(18);
        user.setCreate_time(LocalDateTime.of(2200, 5, 4,3,3));
        usermapper.insertById(user);
    }
    @Test
    void TestdeleteById() {
        usermapper.deleteById(1);
    }
    @Test
    void TestupdateById() {}
    @Test
    void testFindAll() {
        List<User> users = usermapper.findall();
        users.forEach(System.out::println);
    }

}
