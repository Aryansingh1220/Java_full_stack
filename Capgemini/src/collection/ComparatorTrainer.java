package collection;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;
public class ComparatorTrainer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Trainer> tr = new ArrayList<>();
		tr.add(new Trainer(401,"Dingaa","Java"));
		tr.add(new Trainer(427,"Dingiluuu","SQL"));
		tr.add(new Trainer(414,"Drona","Selenium"));
		tr.add(new Trainer(401,"Dumma","J2EE"));
		
		System.out.println("---------Before Sorting With Id----------------");
		for(Trainer t : tr) {
			System.out.println(t);
		}
		
		
		Collections.sort(tr , new SortById());
		

		System.out.println("----------After sorting-------------");
		for(Trainer t : tr) {
			System.out.println(t);
		}
		
		Collections.sort(tr,new SortByName());
		System.out.println("---------Afetr Sorting With Name----------------");
		for(Trainer t : tr) {
			System.out.println(t);
		}
		
		Collections.sort(tr,new Sort2Bynameifidsame());
		System.out.println("---------Afetr Sorting When Id's are same then sort with name----------------");
		for(Trainer t : tr) {
			System.out.println(t);
		}

	}

}
class Trainer{
	int tid;
	String tname;
	String sub;
	Trainer(int tid,String tname,String sub){
		this.tid = tid;
		this.tname = tname;
		this.sub = sub;
	}
	
//	@Override  for tostring
	public String toString() {
		return tid + " " + tname + " " + sub;
	}
}

class SortById implements Comparator<Trainer>{
	//@override
	public int compare(Trainer t1,Trainer t2) {
		return t1.tid - t2.tid;
	}
}

class SortByName implements Comparator<Trainer>{
	//@override
	public int compare(Trainer t1 , Trainer t2) {
		return t1.tname.compareTo(t2.tname);
	}
}

class Sort2Bynameifidsame implements Comparator<Trainer>{
	public int compare (Trainer t1 , Trainer t2) {
		if(t1.tid!=t2.tid) {
			return t1.tid - t2.tid;
		}
		else return t1.tname.compareTo(t2.tname);
	}
}