package PR1.week04.tutorial;

public class VocabBuilderTest {
	static void main(String[] args) {
		VocabularyBuilder vb = new VocabularyBuilder();
		vb.addLine("This is a line and this is the end of the line.");
		vb.addLine("This is another line and this is the end of the file");
		System.out.println(vb.toString());
	}
}
