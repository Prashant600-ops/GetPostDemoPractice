package in.sp.backend;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/mylogin")
public class Login extends HttpServlet
{

	protected void service (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String myemail1=(String)req.getParameter("name1");
		String mypass1=(String)req.getParameter("pass1");
		
		if(myemail1.equals("pradip@123")&& mypass1.equals("12345678"))
		{
			System.out.println("sussesss..");
		}
		else
		{
			System.out.println("faild...");
		}

		
		
		
		
		
		
		
		
		
		
		
	}
}
