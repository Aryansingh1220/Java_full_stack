package filehandling;
import java.io.*;
import java.util.*;
class StudentDemo implements Serializable{
	int sid;
	String name;
	StudentDemo(int sid,String name){
		this.sid=sid;
		this.name=name;
	}
}
public class Student {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		StudentDemo s=new StudentDemo(101,"Aryan");
		//to convert java object to byte 1st create file
		FileOutputStream fs=new FileOutputStream("Student.txt");
		//pass the file ref for ObjectOutputStream
		ObjectOutputStream os=new ObjectOutputStream(fs);
		//passing the student obj ref for ObjectOutputStream
		//inorder to get converted to byte code format
		os.writeObject(s);
		os.close();
		fs.close();
		
		FileInputStream is=new FileInputStream("Student.txt");
		ObjectInputStream ois=new ObjectInputStream(is);
		StudentDemo ss=(StudentDemo)ois.readObject();
		System.out.println(ss.sid);
		System.out.println(ss.name);
		System.out.println(ss);
		
		
		

	}

}
