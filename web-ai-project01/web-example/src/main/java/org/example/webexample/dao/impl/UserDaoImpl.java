package org.example.webexample.dao.impl;

import cn.hutool.core.io.IoUtil;
import org.example.webexample.dao.UserDao;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
//@Component
@Repository
public class UserDaoImpl implements UserDao {
public List<String> findAll(){
    InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt");
    ArrayList<String> lines = IoUtil.readLines(in, "UTF-8", new ArrayList<>());
    return lines;
}
}
