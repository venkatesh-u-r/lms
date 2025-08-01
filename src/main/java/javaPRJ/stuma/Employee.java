package javaPRJ.stuma;

public class Employee {
	private long EmpID;
	private String EmpName;
	private double Empsalary;
	private String Empmail;
	private long EmpPhn;
	
	public Employee(long empID, String empName, double empsalary, String empmail, long empPhn) {
		super();
		EmpID = empID;
		EmpName = empName;
		Empsalary = empsalary;
		Empmail = empmail;
		EmpPhn = empPhn;
	}

	@Override
	public String toString() {
		return "Employee [EmpID=" + EmpID + ", EmpName=" + EmpName + ", Empsalary=" + Empsalary + ", Empmail=" + Empmail
				+ ", EmpPhn=" + EmpPhn + "]";
	}
	
	
	

}
