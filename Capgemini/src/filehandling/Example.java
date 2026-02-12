package filehandling;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.io.*;
public class Example {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//creating folder
		File fs=new File("C:\\FileHandling");
		fs.mkdir();
		
		//creatin subfolder
//		File f1=new File("C:\\FileHandling\\Subfolder");
//		f1.mkdir();
		File f1=new File(fs,"Sample1.java");
		f1.createNewFile();
		
//		
		File f2=new File(fs,"Sample.java");
		f2.createNewFile();
		
		File f3=new File(fs,"Sample2.java");
		f3.createNewFile();
		File f5=new File(fs,"Sample4.txt");
		f5.createNewFile();
		
		
//		File[] folder=fs.listFiles();
//		if(folder!=null) {
//			for(File f4:folder) {
//				System.out.println(f4.getName());
//			}
//		}
//		FileWriter fw = new FileWriter(f2);
//	    fw.write("Welcome to File Handling in Java");
//	    fw.write("\n");// for next line
//	    fw.write("New line");
//	    fw.close();
//	    System.out.println("File created and data written successfully");
//	    
	    
	    
	    BufferedWriter bw=new BufferedWriter(new FileWriter(f5));
	    bw.write("Kya haal");
	    bw.write("\n");
	    bw.write("Sb badhiya");
	    bw.close();
//	    System.out.println(fs.getAbsolutePath());
//	    System.out.println(f2.getAbsolutePath());
//	    FileReader fr=new FileReader(f5);
//	    int read;
//	    while((read=fr.read())!=-1) {
//	    	System.out.println((char)read);
//	    }
//	    fr.close();
	    BufferedReader br=new BufferedReader(new FileReader(f5));
	    String read1=null;
	    while((read1=br.readLine())!=null) {
	    	System.out.println(read1);
	    }
	    br.close();
//	    
	                                                  
	}

}
