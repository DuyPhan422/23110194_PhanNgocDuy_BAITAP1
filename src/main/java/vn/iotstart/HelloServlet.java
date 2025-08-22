package vn.iotstart;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hello")  
public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        
        PrintWriter printWriter = resp.getWriter();
        String name = "";
        
        // Nhận cookie
        Cookie[] cookies = req.getCookies();
        
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("username")) {
                    name = c.getValue();
                    break;
                }
            }
        }

        // Nếu không có tên trong cookie, chuyển hướng đến LoginServlet
        if (name.equals("")) {
            resp.sendRedirect("/vidu1/login");
        } else {
            // Hiển thị lên trang bằng đối tượng PrintWriter()
            printWriter.println("Xin chao " + name);
        }
    }
}
