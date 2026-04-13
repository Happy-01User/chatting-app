package com.mycompany.prog5121;

public class Login 
{

    private String username;
    private String password;
    private String phoneNumber;
    private String firstName;
    private String lastName;

    // Constructor
    public Login(String username, String password, String phoneNumber,String firstName,String lastName)
    {

        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    //  username getter
    public String getUsername()
    {
        return username;
    }

    // 1️⃣ Username check
    public boolean checkUserName()
    {

        if (username.contains("_") && username.length() <= 5)
        {
            return true;
        }

        return false;
    }

    // 2️⃣ Password check
    public boolean checkPasswordComplexity() 
    {

        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        if (password.length() >= 8)
        {

            for (char c : password.toCharArray())
            {

                if (Character.isUpperCase(c))
                {
                    hasUppercase = true;
                }

                if (Character.isDigit(c))
                {
                    hasNumber = true;
                }

                if (!Character.isLetterOrDigit(c))
                {
                    hasSpecial = true;
                }
            }

            if (hasUppercase && hasNumber && hasSpecial)
            {
                return true;
            }
        }

        return false;
    }

    // 3️⃣ Phone number check
    public boolean checkCellPhoneNumber() 
    {
          // Must start with +27 and be max 12 characters
        String regex = "^\\+27\\d{9}$";

        return phoneNumber.matches(regex);

     
    }

    // 4️⃣ Register user
    public String registerUser() 
    {

        if (!checkUserName()) 
        {

            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity()) 
        {

            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        if (!checkCellPhoneNumber())
        {

            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        return "User successfully captured";
    }

    // 5️⃣ Login check
    public boolean loginUser(String enteredUsername, String enteredPassword)
    {

        return username.equals(enteredUsername) && password.equals(enteredPassword);
               
    }

   
    public String returnLoginStatus(boolean status)
    {

        if (status)
        {
            return "Welcome "   + firstName + ", " + lastName   + " it is great to see you again.";
                
        }

        return "Username or password incorrect, please try again.";
    }
}