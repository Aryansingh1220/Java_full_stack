package oops;

public class Prog2 {

		private int emp_salary;
		//setter
		public void setsalary(int emp_salary) {
			if(emp_salary>0) this.emp_salary  = emp_salary;
		}
		//getter
		public int getsalary() {
			return emp_salary;
		}
			public static void main(String[] args) {
				// TODO Auto-generated method stub
				Prog2 e = new Prog2();
				e.setsalary(120000);
				System.out.println("salary of employee: " + e.getsalary());
				
			}

	}


