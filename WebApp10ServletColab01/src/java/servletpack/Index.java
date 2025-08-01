package servletpack;
import java.io.PrintWriter;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.swing.JOptionPane;
public class Index extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    {
        try
        {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            
            Employee emp = Employee.getEmployee();
            int code = emp.getCode();
            String name = emp.getName();
            String adrs = emp.getAddress();
            String gndr = emp.getSex();
            String dofb = emp.getDOB();
            
            
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            
            out.println("<head>");
            out.println("<title>Employee Registration</title>");
            out.println("<script type='text/javascript' src='jscript.js'></script>");
            out.println("<link rel='stylesheet' type='text/css' href='design1.css'></link>");
            out.println("</head>");
            
            out.println("<body>");
            out.println("<table width=100%>");
            out.println("<tr>");
            out.println("<td align=center>");
            out.println("<form method=post action='EmployeeOfficioInfo'>");
            out.println("<div class=heading1>NEW EMPLOYEE REGISTRATION</div>");
            out.println("<div class=heading2>PERSONAL INFORMATION</div>");
            
            out.println("<div class=maincontent>");
            out.println("Employee Code <input type=text name = code class = formatting1 onkeypress='keyChecker()' value="+code+">");
            out.println("Employee Name <input type=text name = name class = formatting1 value='"+name+"'>");
            out.println("<div class=formatting2>Local Address</div> <textarea name=address class=formatting3>"+adrs+"</textarea>");
            out.println("Gender Status <select name=sex class=formatting1 value="+gndr+">");
            out.println("<option value=Male>Male</option>");
            out.println("<option value=Female>Female</option>");
            out.println("<option value=Transgender>Transgender</option>");
            out.println("<option value=Other>Other</option>");
            out.println("</select>");
            
            out.println("Date of Birth <input type=date name=dob class=formatting1 value="+dofb+">");
            out.println("</div>");
            
            out.println("<div class=buttoncontent>");
            out.println("<input type=Submit value='Next...' class=formatting4> &nbsp;&nbsp;&nbsp;&nbsp;");
            out.println("<input type=Reset class=formatting4>");
            out.println("</div>");
            
            out.println("</form>");
            out.println("</td>");
            out.println("</tr>");
            out.println("</table>");
            out.println("</body>");
            
            out.println("</html>");
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
}
