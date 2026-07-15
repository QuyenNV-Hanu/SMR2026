package PR1.week04.tutorial;

import java.util.*;

public class VocabularyBuilder {
	private Set<String> vocab = new LinkedHashSet<>();

	public VocabularyBuilder() {
	}

	// TODO: getters & setters

	public void addLine(String line){
		String[] words = line.split(" ");
		for (int i = 0; i < words.length; i++) {
			if (this.vocab.contains(words[i].toLowerCase())){ // TODO: handle the case: "This" and "this"
				continue;
			}
			this.vocab.add(words[i]);
		}
	}

	@Override
	public String toString() {
		return this.vocab.toString();
	}
}
