public class Employee{
   int emp_id;
   String emp_name;
   String emp_address;
}
public void displaydetails(){
System.out.println(this.emp_id+""+this.emp_name+" "+this.emp_address);
}

public String Employee_address(){
System.out.println(this.emp_address);
}


public String Employee_id(){
System.out.println(this.emp_id);
}

public String Employee_name(){
System.out.println(this.emp_name);
}

public class Department{
   int dept_id;
   String dept_name;
   String _address;
}