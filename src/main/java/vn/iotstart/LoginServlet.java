package vn.iotstart;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")  
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        // Lấy dữ liệu từ tham số của form
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (user != null && pass != null && user.equals("trung") && pass.equals("123")) {
            // Khởi tạo cookie nếu thông tin đúng
            Cookie cookie = new Cookie("username", user);
            cookie.setMaxAge(30);  // Thiết lập thời gian tồn tại 30 giây của cookie
            resp.addCookie(cookie);  // Thêm cookie vào response

            // Chuyển hướng tới trang HelloServlet
            resp.sendRedirect("/vidu1/hello");  // Điều hướng sau khi đăng nhập thành công
        } else {
            // Nếu thông tin không đúng, chuyển hướng tới trang LoginServlet
            resp.sendRedirect("/vidu1/login.html");  // Điều hướng khi thông tin sai
        }
    }
}
