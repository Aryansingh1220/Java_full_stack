package inheritance_2;

public class Right_angled_Triangle extends Triangle {

	Right_angled_Triangle(int base, int height) {
        super(base, height);
    }

    public static void main(String[] args) {
    	Right_angled_Triangle r1 = new Right_angled_Triangle(4, 8);
        r1.display();
    }
}
