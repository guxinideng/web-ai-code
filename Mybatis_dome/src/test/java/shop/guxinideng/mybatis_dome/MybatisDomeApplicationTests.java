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
        user.setUsername("adi'jn");
        user.setName("lijicde");
        user.setPassword("12dc3456");
        user.setAge(48);
        user.setCreate_time(LocalDateTime.of(2100, 5, 4,3,3));
        usermapper.insertById(user);
    }
    @Test
    void TestdeleteById() {
        usermapper.deleteById(1);
    }
    @Test
    void TestupdateById() {
        User user = new User();
        user.setId(2);
        user.setName("dwd");
        user.setPassword("123456");
        usermapper.update(user);
    }
    @Test
    void testFindAll() {
        List<User> users = usermapper.findall();
        users.forEach(System.out::println);
    }

}
