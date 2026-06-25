package org.example.webexample.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data //为所有的方法提供getset方法
@NoArgsConstructor//无参构造
@AllArgsConstructor//有参构造
public class User {
    //1,daqiao,1234567890,大乔,22,2024-07-15 15:05:45
    private Integer id;
    private String username;
    private String password;
    private String name;
    private Integer age;
    private LocalDateTime updateTime;

}
