
package jtech;

import java.util.Scanner;

public class Jtech {

    
    public static void main(String[] args) {
        
        CreateAccount create = new CreateAccount();
        SignUp sign = new SignUp();
        
        Scanner in = new Scanner(System.in);
    do{
        
        System.out.println("Welcome to J- Tech ");
        System.out.println("[1] Create Account");
        System.out.println("[2] Sign in");
        System.out.println("[3] Exit ");
        System.out.print("\nEnter Choice : ");
        int res = in.nextInt();
            
            if ( res == 1 ){
               create.create();
            }
            else if ( res == 2 ){
                sign.Log_in();
            }
            else if ( res == 3 ){
                System.out.println("Thank you For Using!");
                break;
            }
            else{
                
            }
            
    }while(true);
    
    }
    
}
