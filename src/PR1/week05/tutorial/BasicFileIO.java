package PR1.week05.tutorial;

import java.io.File;
import java.io.PrintWriter;

public class BasicFileIO {
	static void main(String[] args) {
		File f = new File("hello.txt");
//		if (f.canWrite()) {
//			System.out.println("Can write");
//		}
		try{
			PrintWriter pw = new PrintWriter(f);
			pw.write("Hello world");
			pw.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
}
