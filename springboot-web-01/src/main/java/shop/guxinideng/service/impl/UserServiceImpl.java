package shop.guxinideng.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import shop.guxinideng.dao.UserDao;
import shop.guxinideng.dao.impl.UserDaoImpl;
import shop.guxinideng.pojo.User;
import shop.guxinideng.service.UserService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static java.util.Arrays.stream;
@Service
public class UserServiceImpl  implements UserService{

    private UserDao userDao = new UserDaoImpl();
    public List<User> findAll(){
        ArrayList<String> lines = userDao.findAll();
        //2.解析用户信息，分装User用户对象
        List<User> userList = lines.stream().map(
                line ->{
                    String[] part = line.split(",");
                    Integer id = Integer.valueOf(part[0]);
                    String username = part[1];
                    String password = part[2];
                    String name = part[3];
                    Integer age = Integer.valueOf(part[4]);
                    LocalDateTime updateTime = LocalDateTime.parse(part[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    return new User(id, username, password, name, age, updateTime);
                }
        ).toList();
        return userList;
    }

}


