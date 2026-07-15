package PR1.week05.tutorial;

import java.io.*;
import java.util.ArrayList;

public class SerializedArray {
	public static void main(String[] args) {
		ArrayList<String> arrayList = new ArrayList<>();
		arrayList.add("This is the first");
		arrayList.add("This is the second");
		arrayList.add("This is the third one");

		try{
			// Write
			FileOutputStream f = new FileOutputStream("data.bin");
			ObjectOutputStream oos = new ObjectOutputStream(f);
			oos.writeObject(arrayList);
			oos.close();
			f.close();
			// Read
			FileInputStream fis = new FileInputStream("data.bin");
			ObjectInputStream ois = new ObjectInputStream(fis);
			ArrayList<String> output = (ArrayList<String>) ois.readObject();
			System.out.println(output.toString());
			ois.close();
			fis.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
