import java.util.Scanner;
public class Palendrome
	{

		public static void main(String[] args)
			{
				Scanner userInput = new Scanner(System.in);
				String word = userInput.nextLine();
				String placeHolder;
				placeHolder=word.replace( " ", "").toLowerCase();
				
				String[] wordArray = placeHolder.split("");
				
				boolean palendrome=true;
				
				for(int i=0; i<wordArray.length;i++)
					{
						
						
						if(wordArray[i].equals((wordArray[(wordArray.length-1)-i])))
							{
								
							}
						else 
							{
								palendrome=false;
							}
					}
				
				if (palendrome==true)
					{
						System.out.println(word+" is a pelndrome.");
					}
				else
					{
						System.out.println(word+" is not a pelndrome.");
					}
				
				
				
	
			}
	}
