package loginsesion;

public class Profile {
	if(session!=null){
		String name=(String)session.getAttribute("name");
		out.print("Chào bạn, "+name+" đến với trang quản lý tài khoản");
		}
		else {
		out.print("Xin vui lòng đăng nhập");
		resp.sendRedirect("/HelloServlet/Login.html");
		}

}
