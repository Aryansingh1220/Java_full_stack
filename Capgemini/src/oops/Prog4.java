package oops;

public class Prog4 {
	private int volume;
	public void setvolume(int volume) {
		if(volume > 0 && volume < 100) this.volume = volume;
	}
	public int getvolume() {
		return volume;
	}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Prog4 e = new Prog4();
			e.setvolume(85);
			System.out.println("Volume : " + e.getvolume());
		

	}

}
