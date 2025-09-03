
package jtech;

import Config.Config;
import java.util.Scanner;

public class CreateAccount {
    
   public void create(){
        String Type = null;
        int id = 1001;
        
        Config con = new Config();
        
        Scanner in = new Scanner(System.in);
        
        
        System.out.print("Enter FirstName : ");
        String name = in.next();
        
        System.out.print("Enter LastName : ");
        String sur = in.next();
        
        System.out.println("Choose a Account Type!");
        System.out.println(" [1] Manager");
        System.out.println(" [2] Staff");
        
        System.out.print("Enter Choice : ");
        int choice = in.nextInt();
        
       switch (choice) {
           case 1:
               Type = "Manager";
               break;
           case 2:
               Type = "Staff";
               break;
           default:
               System.out.println("Invalid Input!");
               break;
       }
        
        String sql = "INSERT INTO User_Account ( Firstname, Lastname, Type) VALUES (?, ?, ?)";

        con.addRecord(sql, name, sur, Type);
            
    }
}
