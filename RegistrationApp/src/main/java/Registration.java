import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Registration extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public Registration() {
		super();
 // TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,
IOException {
		PrintWriter out=response.getWriter();
		String name=request.getParameter("name");
		String phone=request.getParameter("phone");
		String email=request.getParameter("email");
		String attendeesno=request.getParameter("attendeesno");
		Connection con=null;
		Statement s=null;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/realdb","root","sreyas123");
			s=con.createStatement();
			int result=s.executeUpdate("insert into event values('"+name+"','"+phone+"','"+email+"','"+attendeesno+"')");
			out.println("<html><bodybgcolor='wheat'><center><h1>");
			if(result!=0)
				out.println(name+"you are sucessfully registered");
			else
				out.println(name+"you are unable to register,please fill form correctly");
			out.println("</h1></center></body></html>");
			s.close();
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,
	IOException {
	// TODO Auto-generated method stub
	doGet(request, response);
	}
}
