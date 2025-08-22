package loginsesion;

public class Logout {
	HttpSession session = request.getSession();
	session.invalidate();
	request.getRequestDispatcher("Login.html").include(request,
	response);
}
