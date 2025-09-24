import java.util.Scanner;
public class FakeBinary
	{

		public static void main(String[] args)
			{
				Scanner userIntInput = new Scanner(System.in);

				System.out.println("Type numbers and I'll make a fake binary sequence!");
				
				int numbers = userIntInput.nextInt();
				
				String wordNumbers = Integer.toString(numbers);
				
				String[] wordNumbersArray = wordNumbers.split("");
				
				int[] fakeBinary = new int[wordNumbersArray.length];
				
				
				
				for (int i=0; i<wordNumbersArray.length; i++)
					{
					
						fakeBinary[i] = Integer.parseInt(wordNumbersArray[i]);
						
					if(fakeBinary[i]>=5)
							{
								fakeBinary[i] =1;
							}
					else
						{
							fakeBinary[i] = 0;
						}
						
					wordNumbersArray[i] = Integer.toString(fakeBinary[i]);
					System.out.print(wordNumbersArray[i]);
					}
				
			
				
				
			}
	}
//decode (String nm) to turn string into an Integer
//intValue() to turn Integer into int 
