package org.example.webexample.controller;

import org.example.webexample.service.UserService;
import org.example.webexample.service.impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.*;
import java.util.List;

@RestController
public class UserController {
    @Autowired
      private UserService userService;
    @RequestMapping("/list")
    public List list() throws IOException {

       /* InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt");
        ArrayList<String> lines = IoUtil.readLines(in, "UTF-8", new ArrayList<>());
        List<User> userList = lines.stream().map(line -> {
            String[] split = line.split(",");
            Integer id = Integer.parseInt(split[0]);
            String username = split[1];
            String password = split[2];
            String name = split[3];
            Integer age = Integer.parseInt(split[4]);
            LocalDateTime ldt = LocalDateTime.parse(split[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return new User(id, username, password, name, age, ldt);
        }).collect(Collectors.toList());*/

       //return userList;
        return userService.findAll();
    }
}
