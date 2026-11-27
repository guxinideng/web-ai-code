package shop.guxinideng.mybatis_dome.mapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import shop.guxinideng.mybatis_dome.pojo.User;

import java.util.List;

@Mapper
public interface Usermapper {
//    删除用户
    @Delete("delete from User where id = #{id}")
    public void deleteById(Integer id);
//    添加用户
    @Insert("insert into User(username, password, name, age, create_time) values(#{username}, #{password}, #{name}, #{age}, #{create_time})")
    public void insertById(User user);
//    查询所有用户
    @Select("select * from User")
    public List<User> findall();



}
