package extra;

public class Palidrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 131;
        int temp = a;
        int rev = 0;
        while(temp!=0){
            int d = temp%10;
            rev = rev*10+d;
            temp = temp/10;
        }
        if(rev == a){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
		

	}

}
