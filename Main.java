import java.util.Scanner;
import java.util.StringTokenizer;

class Main
{
    public static void main(String[] args)

    //This is an application that can be used as a calculator, with user input

    {
        //VARIABLES
        int[] intOptions = {0, 1, 2, 3, 4, 5, 6};//ADD, SUBTRACT, MULTIPLY, DIVIDE, MODULUS, POWER OF, EXIT
        int userInput1;
        int userInput2;
        int userInput3;
        int sum = 0;

        //INSTANCE of the scanner class to read in user input
        Scanner sc1 = new Scanner(System.in);

        System.out.println("****Welcome to the Calculator Application****");
        System.out.println("Please select one of the following options: " + intOptions[0] + " to ADD, " + intOptions[1] + " to SUBTRACT, " + intOptions[2] + " to MULTIPLY, " + intOptions[3] + " to DIVIDE, " + intOptions[4] + " to find MODULUS, " + intOptions[5] + " to get the POWER OF or " + intOptions[6] + " to EXIT");
        userInput1 = sc1.nextInt();

        if(userInput1 == intOptions[0])
        {
            System.out.println("Please enter an INTEGER value");//ask user to enter a value
            userInput2 = sc1.nextInt();//Store
            System.out.println("Please select a 2nd INTEGER value");//ask user to enter a 2nd value
            userInput3 = sc1.nextInt();//store
            sum = userInput2 + userInput3; //ADDITON SUM
            System.out.println("The sum is: " + userInput2 + " + " + userInput3 + " = "  +sum);//DISPLAY
        }
        else if(userInput1 == intOptions[1])
        {
            System.out.println("Please enter an INTEGER value");//ask user to enter a value
            userInput2 = sc1.nextInt();//Store
            System.out.println("Please select a 2nd INTEGER value");//ask user to enter a 2nd value
            userInput3 = sc1.nextInt();//store
            sum = userInput2 - userInput3; //SUBTRACTING sum
            System.out.println("The sum is: " + userInput2 + " - " + userInput3 + " = "  +sum);//DISPLAY
        }
        else if(userInput1 == intOptions[2])
        {
            System.out.println("Please enter an INTEGER value");//ask user to enter a value
            userInput2 = sc1.nextInt();//Store
            System.out.println("Please select a 2nd INTEGER value");//ask user to enter a 2nd value
            userInput3 = sc1.nextInt();//store
            sum = userInput2 * userInput3; //MULTIPLICATION sum
            System.out.println("The sum is: " + userInput2 + " * " + userInput3 + " = "  +sum);//DISPLAY
        }
        else if(userInput1 == intOptions[3])
        {
            System.out.println("Please enter an INTEGER value");//ask user to enter a value
            userInput2 = sc1.nextInt();//Store
            System.out.println("Please select a 2nd INTEGER value");//ask user to enter a 2nd value
            userInput3 = sc1.nextInt();//store
            sum = userInput2 / userInput3; //DIVISION sum
            System.out.println("The sum is: " + userInput2 + " / " + userInput3 + " = "  +sum);//DISPLAY
        }
        else if(userInput1 == intOptions[4])
        {
            System.out.println("Please enter an INTEGER value");//ask user to enter a value
            userInput2 = sc1.nextInt();//Store
            System.out.println("Please select a 2nd INTEGER value");//ask user to enter a 2nd value
            userInput3 = sc1.nextInt();//store
            sum = userInput2 % userInput3; //MODULUS sum
            System.out.println("The sum is: " + userInput2 + " % " + userInput3 + " = "  +sum);//DISPLAY
        }

        else if(userInput1 == intOptions[5])
        {
            System.out.println("Please enter an INTEGER value");//ask user to enter a value
            userInput2 = sc1.nextInt();//Store
            System.out.println("Please select a 2nd INTEGER value");//ask user to enter a 2nd value
            userInput3 = sc1.nextInt();//store
            double sum1 = Math.pow(userInput2, userInput3); //POWER OF sum
            System.out.println("The sum is: " + userInput2 + " ^ " + userInput3 + " = "  +sum1);//DISPLAY
        }
        else if (userInput1 == intOptions[6])
        {
            System.out.println("Exiting App, Goodbye!");//exiting app
            System.exit(0);
        }

        else
        {
            System.out.println("Invalid selection!"); //if end user selects outside of values 0-6
        }

    }

}