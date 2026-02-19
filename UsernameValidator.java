import java.util.*;
public class UsernameValidator{
	public static void main(String args[]){
	Scanner input = new Scanner(System.in);

		System.out.print("Enter UserName: ");
		String username = input.nextLine();

		if (username.length() >= 8 && !(username.contains(" ")) && Character.isLetter(username.charAt(0))){
			System.out.println("User name is VALID");
		}
		else{
			System.out.println("User name is INVALID");
		}
	}
}