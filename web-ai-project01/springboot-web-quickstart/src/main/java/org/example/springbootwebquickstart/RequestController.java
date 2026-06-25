package org.example.springbootwebquickstart;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RequestController {
    @RequestMapping("/request")
    public String Request(HttpServletRequest request){
        String method=request.getMethod();
        System.out.println("请求方式:"+method);

        String url= String.valueOf(request.getRequestURL());
        System.out.println("请求URL地址："+url);

        String uri=request.getRequestURI();
        System.out.println("请求URI地址："+uri);

        String protocol = request.getProtocol();
        System.out.println("请求协议："+protocol);

        String name=request.getParameter("name");
        System.out.println("请求参数："+name);

        String accept = request.getHeader("Accept");
        System.out.println("请求头："+accept);

return "ok " ;
    }
}
