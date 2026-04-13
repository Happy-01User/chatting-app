package com.mycompany.prog5121;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Scanner;

public class Prog5121 
{

    public static void main(String[] args)
    {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Login> users = new ArrayList<>();

        System.out.println("Welcome to our Chat Application 2026");

        while (true)
        {

            System.out.println("\nMain Menu");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice)
            {

                // Rgistration

                case 1:// registration

                    System.out.print("Enter First Name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Enter Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String password = scanner.nextLine();

                    System.out.print("Enter south african phone Number eg(+27xxxxxxxxx): ");
                    String phoneNumber = scanner.nextLine();

                    Login newUser = new Login( username, password, phoneNumber, firstName, lastName);
                            

                    String result = newUser.registerUser();
                    System.out.println(result);

                    if (result.equals("User successfully registered."))
                    {
                        users.add(newUser);
                    }

                    break;

                // case 2 Login

                case 2: // login 

                    if (users.isEmpty())
                    {

                        System.out.println(  "No users registered yet.");
                        break;
                    }
                    

                    System.out.print("Enter Username: ");
                    String enteredUsername = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String enteredPassword = scanner.nextLine();

                    boolean found = false;

                    for (Login user : users)
                    {

                        boolean status =user.loginUser(  enteredUsername, enteredPassword );

                        if (status) 
                        {

                            System.out.println(user.returnLoginStatus(true));      
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                    {

                        System.out.println("Username or password incorrect, please try again.");
                        
                    }

                    break;

                // case 3  Exit

                case 3:// exit

                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:

                    System.out.println(  "Invalid option. Choose 1, 2 or 3.");
                           
                   
            }
        }
    }
}

