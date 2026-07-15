package PR1.week04.tutorial;

public class PasswordVerifier {
	private String password;

	public PasswordVerifier(String password) {
		this.password = password;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int evaluatePassword(){
		int point = 0;
		// length >= 8, >= 12
		point += evaluatePasswordLength();
		// at least one uppercase letter
		point += isContainsAtLeastOneLowercase();
		// at least one lowercase letter
		point += isContainsAtLeastOneUppercase();
		// at least one digit
		point += isContainsAtLeastOneDigit();
		// at least one special character
		point += isContainsSpecialCharacter();
		return point;
	}

	public int isContainsAtLeastOneUppercase(){
		int result = 0;
		for (int i = 0; i < this.getPassword().length(); i++) {
			if (Character.isUpperCase(this.getPassword().charAt(i))) {
				result = 1;
				break;
			}
		}
		return result;
	}

	public int isContainsAtLeastOneLowercase(){
		int result = 0;
		for (int i = 0; i < this.getPassword().length(); i++) {
			if (Character.isLowerCase(this.getPassword().charAt(i))) {
				result = 1;
				break;
			}
		}
		return result;
	}
	public int isContainsAtLeastOneDigit(){
		int result = 0;
		for (int i = 0; i < this.getPassword().length(); i++) {
			if (Character.isDigit(this.getPassword().charAt(i))) {
				result = 1;
				break;
			}
		}
		return result;
	}
	public int isContainsSpecialCharacter(){
		int result = 0;
		for (int i = 0; i < this.getPassword().length(); i++) {
			if (!Character.isLetterOrDigit(this.getPassword().charAt(i))) {
				result = 1;
				break;
			}
		}
		return result;
	}

	public int evaluatePasswordLength(){
		int passwordLength = this.getPassword().length();
		if (passwordLength < 8) {
			return 0;
		} else if (passwordLength >= 8 && passwordLength < 12) {
			return 1;
		}else {
			return 2;
		}
	}

	@Override
	public String toString() {
		return "Password: " + this.getPassword();
	}
}
