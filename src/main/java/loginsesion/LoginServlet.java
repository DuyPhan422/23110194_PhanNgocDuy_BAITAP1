package loginsesion;

public class LoginServlet {
	String username = request.getParameter("username");
	String password = request.getParameter("password");
	if (username.equals("trungnh")&& password.equals("123")) {
	out.print("Chào mừng bạn, " + username);
	HttpSession session = request.getSession();
	session.setAttribute("name", username);
	} else {
	out.print("Tài khoản hoặc mật khẩu không chính xác");
	request.getRequestDispatcher("Login.html").include(request,
	response);
	}
}
