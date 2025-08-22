package loginsession;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile")
public class Profile extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Lấy session hiện tại
        HttpSession session = request.getSession(false); // false -> không tạo session mới nếu không có session hiện tại

        // Kiểm tra session có tồn tại và có thông tin người dùng
        if (session != null) {
            String name = (String) session.getAttribute("name");
            out.print("Chào bạn, " + name + " đến với trang quản lý tài khoản");
        } else {
            out.print("Xin vui lòng đăng nhập");
            response.sendRedirect("/BaiThucHanh1/loginsession.html");  // Sử dụng response thay vì resp
        }
    }
}

