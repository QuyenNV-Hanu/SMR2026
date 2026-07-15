package PR1.week05.tutorial;


import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class FileBlankRemover {
	static void main(String[] args) {
		File f = new File("hello.txt");
		File outputFile = new File("output.txt");
		int count = 1;
		if (f.exists() && f.isFile() && f.canRead()){
			try{
				if (!outputFile.exists()){
					outputFile.createNewFile();
				}
				PrintWriter pw = new PrintWriter(outputFile);
				Scanner sc = new Scanner(f);
				while (sc.hasNextLine()){
					String nextLine = sc.nextLine().trim();
//					System.out.println(nextLine);
					if (!nextLine.isBlank()) {
//						System.out.println(nextLine);
						pw.write(count + ". " + nextLine);
						pw.println();
						count++;
					}
				}
				pw.close();
				sc.close();
			}catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}else{
			System.err.println("This can be a directory or not exist or can not read");
		}
	}
}
