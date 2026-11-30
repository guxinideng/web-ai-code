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
        user.setId(7);
        user.setUsername("ijadan");
        user.setName("ladicde");
        user.setPassword("1adc3456");
        user.setAge(43);
        user.setCreate_time(LocalDateTime.of(2120, 5, 4,3,3));
        usermapper.insertById(user);
    }
    @Test
    void TestdeleteById() {
        usermapper.deleteById(3);
    }
    @Test
    void TestupdateById() {
        User user = new User();
        user.setId(2);
        user.setName("dwd");
        user.setPassword("12w6");
        usermapper.updateById(user);
    }
    @Test
    void testFindAll() {
        List<User> users = usermapper.findall();
        users.forEach(System.out::println);
    }

}
