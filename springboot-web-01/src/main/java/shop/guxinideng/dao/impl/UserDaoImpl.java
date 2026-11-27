package shop.guxinideng.dao.impl;

import cn.hutool.core.io.IoUtil;
import org.springframework.stereotype.Repository;
import shop.guxinideng.dao.UserDao;
import shop.guxinideng.pojo.User;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
@Repository
public class UserDaoImpl implements UserDao {

    public ArrayList<String> findAll(){
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("test1.txt");
        ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8,new ArrayList<>());
        return lines;
    }
}
