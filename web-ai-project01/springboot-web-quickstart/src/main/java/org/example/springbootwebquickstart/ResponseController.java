package org.example.springbootwebquickstart;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class ResponseController {
    @RequestMapping("/response")
    public void Response(HttpServletResponse response) throws IOException {
        //响应状态码
        response.setStatus(404);
        //响应头
        response.setHeader("age","qjj");
        //响应体
        response.getWriter().write("<h1>hello response</h1>");

    }

    @RequestMapping("/response2")
    public ResponseEntity<String> response2(){
        return ResponseEntity.status(404).header("age","10086").body("<h1>hello</h1>");
    }
}
