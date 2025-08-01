package servletpack;

import java.io.PrintWriter;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.swing.JOptionPane;

public class DataSubmitPage extends HttpServlet
{

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    {
        
        try
        {
            PrintWriter out = response.getWriter();
            response.setContentType("text/html;charset=UTF-8");
            Employee emp = Employee.getEmployee();
            int slry = Integer.parseInt(request.getParameter("sal"));
            String dept = request.getParameter("dept");
            int bons = Integer.parseInt(request.getParameter("bonus"));
            String dofj = request.getParameter("doj");
            
            emp.setEmployeeOfficio(slry, dept, bons, dofj);
            
//          --------------------------Hit Counter----------------------------
            int serial = 1;
            if(System.getProperty("serial") != null)
                serial = Integer.parseInt(System.getProperty("serial"))+1;
            System.setProperty("serial", String.valueOf(serial));
//          -----------------------------------------------------------------
            
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>New Employee Detail</title>");
            out.println("<link rel='stylesheet' type='text/css' href='design003.css'></link>");
            out.println("</head>");
            out.println("<body>");
            out.println("<table width=100%>");
            out.println("<tr>");
            out.println("<td align=center>");
            
            out.println("<div class=header>DETAIL OF EMPLOYEE#"+serial+"</div>");
            out.println("<div class=torso>");
            
            out.println("<div class=dataLeft>Employee Code</div>");
            out.println("<div class=dataRight>"+emp.getCode()+"</div>");
            out.println("<div class=dataLeft>Employee Name</div>");
            out.println("<div class=dataRight>"+emp.getName()+"</div>");
            out.println("<div class=addressLeft>Local Address</div>");
            out.println("<div class=addressRight>"+emp.getAddress()+"</div>");
            out.println("<div class=dataLeft>Gender Status</div>");
            out.println("<div class=dataRight>"+emp.getSex()+"</div>");
            out.println("<div class=dataLeft>Date of Birth</div>");
            out.println("<div class=dataRight>"+emp.getDOB()+"</div>");
            out.println("<div class=dataLeft>Basic Salary</div>");
            out.println("<div class=dataRight>"+emp.getSal()+"</div>");
            out.println("<div class=dataLeft>Department</div>");
            out.println("<div class=dataRight>"+emp.getDept()+"</div>");
            out.println("<div class=dataLeft>Bonus</div>");
            out.println("<div class=dataRight>"+emp.getBonus()+"</div>");
            out.println("<div class=dataLeft>Date of Join</div>");
            out.println("<div class=dataRight>"+emp.getDOJ()+"</div>");
            out.println("</div>");
            
            out.println("<div class='buttoncontent noPrint'>");
            out.println("<a href='Index'><input type=button value='New Entry' class=formatButton></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
            out.println("<input type=button value='Print' class=formatButton onclick='window.print();'>");
            out.println("</div>");
            
            
            out.println("</td>");
            out.println("</tr>");
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
            emp.setEmployeeBio(0, "", "", "Male", "");
            emp.setEmployeeOfficio(0, "", 0, "");
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
}

        
        


