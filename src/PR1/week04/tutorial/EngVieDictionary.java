package PR1.week04.tutorial;

import java.util.HashMap;
import java.util.Map;

public class EngVieDictionary {
	private Map<String, String> dictionary;

	public EngVieDictionary(){
		this.dictionary = new HashMap<>();
		this.dictionary.put("Hello", "Xin chao");
		this.dictionary.put("World", "The gioi");
	}

	// TODO: Implement getters & setters

	public String lookup(String word) {
		if (this.dictionary.containsKey(word)) {
			return this.dictionary.get(word);
		}else {
			return "Meaning not found!";
		}
	}
}
