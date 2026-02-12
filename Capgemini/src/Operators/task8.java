package Operators;

public class task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String user = "admin", passw = "1234";
        String inUser = "admin", inPass = "1234";
        int attempts = 2;
        boolean locked = false;
        boolean login = user.equals(inUser) && passw.equals(inPass) && !locked;
        attempts += login ? 0 : 1;
        locked = attempts >= 3;
        System.out.println("Login: " + (login ? "Success" : "Failed") + ", Locked: "+locked);
		

	}

}
