import java.util.Scanner;
public class Backwards
	{

		public static void main(String[] args)
			{
			Scanner userInput = new Scanner(System.in);

		
			System.out.println("Enter some words or letters of somethin'");
			String input= userInput.nextLine();
			
			String[] inputArray=input.split("");
			
			for(int i=inputArray.length-1; i>=0; i--)
				{
					System.out.print(inputArray[i]);
				}
			
			}

	}
