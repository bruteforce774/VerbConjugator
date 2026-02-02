
public class VerbConjugator {
	
	public static String conjugate(String root, String vowel1, String vowel2, String vowel3, String suffix) {
	    StringBuilder sb = new StringBuilder();
	    
	    sb.append(root.charAt(0));
	    sb.append(vowel1);
	    sb.append(root.charAt(1));
	    sb.append(vowel2);
	    sb.append(root.charAt(2));
	    sb.append(vowel3);
	    sb.append(suffix);
	    
	    return sb.toString();
	}

	public static void main(String[] args) {
		System.out.println(conjugate("ktv", "a", "a", "", ""));
	}

}
