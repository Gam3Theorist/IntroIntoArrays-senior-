import java.util.Scanner;
public class VowelCounting
	{

		public static void main(String[] args)
			{
				Scanner userInput = new Scanner(System.in);

				System.out.println("Type a sentence and I'll count the vowels!");
				
				int vowels=0;
				
				String words= userInput.nextLine();
				
				String[] wordsArray=words.split("");
				
				for(int i=0; i<wordsArray.length; i++)
					{
						if (wordsArray[i].equals("a") || wordsArray[i].equals("e") || wordsArray[i].equals("i") || wordsArray[i].equals("o") || wordsArray[i].equals("u"))
							{
							vowels++;	
							}
						
					}
				
				System.out.println("This contained "+vowels+" vowels.");
			
			
			}
	
	}
