package servletpack;
public class Employee
{
    private int code;
    private String name;
    private String address;
    private String sex;
    private String dob;
    private int sal;
    private String dept;
    private int bonus;
    private String doj;
    private static Employee emp = new Employee();
    private Employee()
    {
        code = 0;
        name = "";
        address = "";
        sex = "";
        dob = "";
        sal = 0;
        dept = "";
        bonus = 0;
        doj = "";
    }
    private Employee(int code,String name,String address,String sex,String dob,int sal,String dept,int bonus,String doj)
    {
        this.code = code;
        this.name = name;
        this.address = address;
        this.sex = sex;
        this.dob = dob;
        this.sal = sal;
        this.dept = dept;
        this.bonus = bonus;
        this.doj = doj;
    }
    public void setEmployeeBio(int code,String name,String address,String sex,String dob)
    {
        this.code = code;
        this.name = name;
        this.address = address;
        this.sex = sex;
        this.dob = dob;
    }
    public void setEmployeeOfficio(int sal,String dept,int bonus,String doj)
    {
        this.sal = sal;
        this.dept = dept;
        this.bonus = bonus;
        this.doj = doj;
    }
    public int getCode(){return code;}
    public String getName(){return name;}
    public String getAddress(){return address;}
    public String getSex(){return sex;}
    public String getDOB(){return dob;}
    public int getSal(){return sal;}
    public String getDept(){return dept;}
    public int getBonus(){return bonus;}
    public String getDOJ(){return doj;}
    public static Employee getEmployee(){return emp;}
}
