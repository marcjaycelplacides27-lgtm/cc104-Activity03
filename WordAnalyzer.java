import java.util.*;
public class WordAnalyzer{
	public static void main(String args[]){
	Scanner input = new Scanner(System.in);

	System.out.print("Enter sentence: ");
	String user = input.nextLine();
	String words[] = user.split(" ");
	String longest = words[0];

	for(int x = 0; x< words.length; x++){
		if(words[x].length() >= longest.length()){
 		longest = words[x];
		}		
	}

	System.out.println("\nWithout vowels: "+ user.replaceAll("[aeiouAEIOU]","*"));
	System.out.println("Longest word: "+ longest );
	
	}
}