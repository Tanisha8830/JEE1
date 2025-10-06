import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Servlet implementation class ServletAction
 */
@WebServlet("/ServletAction")
public class ServletAction extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletAction() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fullname = request.getParameter("fullname");
		String password = request.getParameter("password");
		String email = request.getParameter("email");
		String username = request.getParameter("username");
		String confirm_password = request.getParameter("confirm_password");
		
		
		PrintWriter out = response.getWriter();
		out.print(fullname);
		out.print(email);
		out.print(username);
		out.print(password);
		out.print(confirm_password);
		
		
	
	try {
		//Dynamic Connection
		Class.forName("com.mysql.cj.jdbc.Driver"); //driverClass path
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/nacs1", "root", "vine96");
		
		
	}catch (Exception e) {
		
	}
	
	
	
	}
}