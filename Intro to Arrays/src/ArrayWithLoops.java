
public class ArrayWithLoops
	{

		public static void main(String[] args)
			{
				int[] number = new int[100];
				
				int oddCounter=0;
				int evenCounter=0;
				
				for(int i=0; i<number.length; i++)
					{
						number[i]=(int)(Math.random()*90)+10;
						
						if(number[i]%2==1)
							{
								oddCounter++;
							}
						else
							{
								evenCounter++;
							}
					}
				
				System.out.println("There were "+oddCounter+" odd numbers and "+evenCounter+" even numbers.");
				
				
				

			}
	}
