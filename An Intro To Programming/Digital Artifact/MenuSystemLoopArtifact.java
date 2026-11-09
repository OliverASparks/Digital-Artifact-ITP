///
/// ORIGINAL CODE FROM OLD TASK - IGNORE FOR NOW
///

// import java.util.Scanner;
// public class MenuSystemLoopArtifact {
    

    
//     public static void main(String[] args) {
//         // GET USER PERSONAL INFORMATION

//         Scanner inputScanner = new Scanner(System.in); // creates a new scanner
//         System.out.println("Hello and welcome to the noughts and crosses game. Let's customise your experience here");

//         System.out.println("player 1: What is your name? "); // asks user for first na,e
//         String PlayerOneName = inputScanner.nextLine();
        
//         System.out.println("Welcome " + PlayerOneName + ", what symbol would you like to play as ? "); // asks user for surname
//         String surname = inputScanner.nextLine();
        
//         System.out.println("What company do you work at, " + firstName + "?"); // asks user for company
//         String company = inputScanner.nextLine();
        
//         System.out.println("Nice company! How long have you worked at " + company + "? "); // asks user for length of work
//         String lengthOfWork = inputScanner.nextLine();
        
//         System.out.println("Thank you! We have gathered the information about you");  // summary msg
//         System.out.println(firstName + " " + surname + " has worked at " + company + " for " + lengthOfWork); //output prompt
       
//         // Get user input for menu choice 
//         int inputChoice = 0;
//         boolean isInputValid = false;
//         boolean isProgFinished = false;
//         while (isProgFinished == false) { // loops until the user confirms they are done with the programme by entering "yes"
//             do  { // get their input until they choose a valid menu input
//                 System.out.println("PLEASE SELECT AN OPTION BY ENTERING THE NUMBER: 1: Display name | 2: Show work location | 3: See length of work | 4: Surprise me!");
//                 inputChoice = inputScanner.nextInt();
//                 inputScanner.nextLine();
                
//                     if (inputChoice >= 1 && inputChoice <= 4)  // Checks the users input is valid
//                     {
//                         isInputValid = true; // escapes the loop
//                         System.out.println("input valid!");
//                     }
//                     else {
//                         System.out.println("That is not a integer between 1-4 -> invalid ");
//                     }
                
             
//              } 
//              while (isInputValid == false) ;
        
//         if (inputChoice == 1) { // directs the user to the correct function depending on their input -> to run the output
//             menuOption1(firstName,surname);
//         }
//         else if (inputChoice == 2) {
//             menuOption2(firstName,company);
//         }
//         else if (inputChoice == 3) {
//             menuOption3(firstName,company, lengthOfWork);
//         }
//         else if (inputChoice == 4) {
//             menuOption4(firstName);
//         }
//         else {
//             System.out.println( firstName + ", that is not a valid choice!"); // error for an invalid choice 
//         }


//         System.out.println("Are you done using the programme? enter yes or no ");
//         String userHasDoneInput = inputScanner.nextLine();
//         if (userHasDoneInput.toLowerCase().equals("yes")) { // if user enters yes, end prog, else assume no and exit
//         isProgFinished = true;
//         System.out.println("Thank you for using the menu today, " + firstName + " - goodbye!"); // goodbye exit message
//     }
//     } 
    
       
//     }
//     // METHODS FOR ALL THE CLASSES  
//     private static void menuOption1(String firstName, String surname) {  // runs the output for menu option 1
//         System.out.println("Hello there " + firstName + " " + surname + ", we hope you are doing well");

//     }
//     private static void menuOption2(String firstName, String company) { // runs the output for menu option 2
//         System.out.println("Congrats " + firstName + " you work at " + company);

//     }
//     private static void menuOption3(String firstName, String company, String lengthOfWork) { // runs the output for menu option 3
//         System.out.println("Hello " + firstName + ", you have worked at " + company + " for " + lengthOfWork);

//     }
//     private static void menuOption4(String firstName) { // runs the output for menu option 4
//         System.out.println("Hello " + firstName + ", we hope you brought pizza to the pizza party!");

//     }

// }



