import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CalculatorServlet extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String n1 = request.getParameter("num1");
        String n2 = request.getParameter("num2");
        String op = request.getParameter("operation");

        int num1 = Integer.parseInt(n1);
        int num2 = Integer.parseInt(n2);
        int result = 0;

        if (op.equals("add")) {
            result = num1 + num2;
        } else if (op.equals("sub")) {
            result = num1 - num2;
        } else if (op.equals("mul")) {
            result = num1 * num2;
        } else if (op.equals("div")) {
            result = num1 / num2;
        }

        out.println("<html><body>");
        out.println("<h2>Calculator Result</h2>");
        out.println("Result: " + result);
        out.println("<br><br>");
        out.println("<a href='index.html'>Go Back</a>");
        out.println("</body></html>");
    }
}
