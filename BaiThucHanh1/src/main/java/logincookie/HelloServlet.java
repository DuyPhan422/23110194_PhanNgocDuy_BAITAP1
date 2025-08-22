package logincookie;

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
        
        // Kiểm tra cookies không null
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("username")) {
                    name = c.getValue();
                    break;  // Không cần duyệt tiếp khi tìm thấy cookie "username"
                }
            }
        }

        // Nếu không có cookie "username", chuyển hướng về trang login
        if (name.equals("")) {
            resp.sendRedirect("/BaiThucHanh1/login");
        } else {
            // Hiển thị lên trang bằng đối tượng PrintWriter()
            printWriter.println("Xin chào " + name);
        }
    }
}