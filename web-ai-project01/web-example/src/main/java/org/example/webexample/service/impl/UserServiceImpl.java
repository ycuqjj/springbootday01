package org.example.webexample.service.impl;

import org.example.webexample.dao.UserDao;
import org.example.webexample.dao.impl.UserDaoImpl;
import org.example.webexample.pojo.User;
import org.example.webexample.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

//@Component
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;//程序运行时会自动查询容器中的Bean对象，并赋值给该成员变量
    @Override
    public List<User> findAll(){
       List<String> lines= userDao.findAll();
        return lines.stream().map(line -> {
            String[] split = line.split(",");
            Integer id = Integer.parseInt(split[0]);
            String username = split[1];
            String password = split[2];
            String name = split[3];
            Integer age = Integer.parseInt(split[4]);
            LocalDateTime ldt = LocalDateTime.parse(split[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return new User(id, username, password, name, age, ldt);
        }).collect(Collectors.toList());
    }
}
