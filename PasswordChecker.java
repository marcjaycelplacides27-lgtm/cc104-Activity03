import java.util.*;
public class PasswordChecker{
    public static void main(String args[]){ 
    Scanner input = new Scanner(System.in);

	System.out.print("Enter Password : ");
	String pass = input.nextLine();
	int strength = 0;

	if(pass.matches(".*[a-z].*")){
	 strength++;
	}

	if(pass.matches(".*[A-Z].*")){
	 strength++;
	}

	if(pass.matches(".*[1-9].*")){
	 strength++;
	}

	if(pass.length() >= 8){
	 strength++;
	}

	if(strength <= 2){
	  System.out.println("Password is WEAk");
	}
	else if(strength == 3){
	  System.out.println("Password is MODERATE");
	}
	else{
	  System.out.println("Password is STRONG");
	}
    }
}