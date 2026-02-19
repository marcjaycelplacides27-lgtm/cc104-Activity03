import java.util.*;
public class EmailChecker{
	public static void main(String args[]){
	Scanner input = new Scanner(System.in);

		System.out.print("Enter UserName: ");
		String email = input.nextLine();

		if (email.contains("@") && email.contains(".") && !(email.startsWith("@")) && (email.endsWith(".com") || email.endsWith(".edu"))){
			System.out.println("User name is VALID");
		}
		else{
			System.out.println("User name is INVALID");
		}
	}
}