package logincookie;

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

        // Kiểm tra nếu username hoặc password là null hoặc rỗng
        if (user != null && pass != null && user.equals("trung") && pass.equals("123")) {
            // Khởi tạo cookie nếu thông tin đúng
            Cookie cookie = new Cookie("username", user);  // Tạo cookie với tên "username"
            cookie.setMaxAge(30);  // Đặt thời gian sống của cookie là 30 giây
            resp.addCookie(cookie);  // Thêm cookie vào response

            // Chuyển sang trang HelloServlet
            resp.sendRedirect("/BaiThucHanh1/hello");
        } else {
            // Nếu thông tin sai, chuyển hướng về trang login
            resp.sendRedirect("/BaiThucHanh1/logincookie.html");
        }
    }
}
