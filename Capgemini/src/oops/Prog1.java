package oops;

public class Prog1 {
		// TODO Auto-generated method stub
		private int studentmarks;
		//setter
		public void setmarks(int studentmarks) {
			this.studentmarks = studentmarks;
			
		}
		//getter
		public int getmarks() {
			return studentmarks;
		}
			public static void main(String[] args) {
				// TODO Auto-generated method stub
				Prog1  e = new Prog1();
				e.setmarks(95);
				System.out.println("student marks: " + e.studentmarks);
		

	}

}
