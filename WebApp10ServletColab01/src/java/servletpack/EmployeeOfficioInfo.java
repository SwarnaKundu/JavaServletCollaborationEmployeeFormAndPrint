package servletpack;
import java.io.PrintWriter;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.swing.JOptionPane;
public class EmployeeOfficioInfo extends HttpServlet
{
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    {
        try
        {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            
            Employee emp = Employee.getEmployee();
            int code = Integer.parseInt(request.getParameter("code"));
            String name = request.getParameter("name");
            String adrs = request.getParameter("address");
            String gndr = request.getParameter("sex");
            String dofb = request.getParameter("dob");
            emp.setEmployeeBio(code, name, adrs, gndr, dofb);
            
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            
            out.println("<head>");
            out.println("<title>Employee Registration</title>");
            out.println("<script type='text/javascript' src='jscript.js'></script>");
            out.println("<link rel='stylesheet' type='text/css' href='design2.css'></link>");
            out.println("</head>");
            
            out.println("<body onload='initDOJ()'>");
            out.println("<table width=100%>");
            out.println("<tr>");
            out.println("<td align=center>");
            out.println("<form method=post action='DataSubmitPage'>");
            out.println("<div class=heading1>NEW EMPLOYEE REGISTRATION</div>");
            out.println("<div class=heading2>ADMINISTRATIVE INFORMATION</div>");
            out.println("<div class=maincontent>");
            out.println("Code &nbsp;&nbsp;<input type=text name=code class='formatText formatText1' readonly value="+code+"> ");
            out.println("Name &nbsp;<input type=text name=name class='formatText formatText2' readonly value='"+name+"'><br>");
            out.println("Address <input type=text name=address class='formatText formatText3' readonly value='"+adrs.replace('\n', ',')+"'><br>");
            out.println("Gender <input type=text name=sex class='formatText formatText1' readonly value="+gndr+"> ");
            out.println("DOB &nbsp;&nbsp;<input type=text name=dob class='formatText formatText2' readonly value="+dofb+"><br>");
           
            out.println("Salary <input type=text name=sal class='formatText formatText1' onkeypress='keyChecker()'>");
            out.println("Dept &nbsp;<select name='dept' class='formatText formatText2'>");
            out.println("<option value='Accounts'>Accounts</option>");
            out.println("<option value='Marketing'>Marketing</option>");
            out.println("<option value='Production'>Production</option>");
            out.println("<option value='Transport'>Transport</option>");
            out.println("<option value='Research'>Research</option>");
            out.println("</select><br>");
            
            
            out.println("Bonus &nbsp;<input type=text name=bonus class='formatText formatText1' onkeypress='keyChecker()'>");
            out.println("DOJ &nbsp;<input type=date id=doj name=doj class='formatText formatText2'>");
            out.println("</div>");
            out.println("<div class= buttoncontent>");
            out.println("<a href='Index'><input type=button value=Back class=formatButton></a>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<input type=Submit class=formatButton>");
            out.println("&nbsp;&nbsp;&nbsp;&nbsp;<input type=Reset class=formatButton>");
            
            out.println("</body>");
            out.println("</html>");
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
}
