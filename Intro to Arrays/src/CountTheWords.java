import java.util.Scanner;
public class CountTheWords
	{

		public static void main(String[] args)
			{
				Scanner userInput = new Scanner(System.in);
				
				System.out.println("Type words and I'll say how many words there are!");
				
				String words = userInput.nextLine();
				
				String[] wordsArray=words.split(" ");
				
				System.out.println("You have "+(wordsArray.length)+" words!");
			}

	}
