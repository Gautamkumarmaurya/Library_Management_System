package com.subString.database.Dao;

import com.subString.database.Entity.User;
import com.subString.database.Entity.issuedBook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public User get(int userid) {
        String sql = "select * from users where userid = ?";

        User user1 = jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            User user = new User();
            user.setUserId(rs.getInt("userid"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setCity(rs.getString("city"));
            user.setSalary(rs.getInt("salary"));

            return  user;
        }, userid);
        return user1;
    }

}
