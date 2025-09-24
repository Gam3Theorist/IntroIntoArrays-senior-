
public class ArrayChallenge
	{

		public static void main(String[] args)
			{

			int[] array = new int[5];

				
			boolean filled = false;
			int attempts = 0;

				while (filled == false)
					{

						for (int i =0; i<array.length; i++)
							{
								int random = (int) (Math.random() * 5) + 1;
								array[i]=random;
								System.out.println(array[i]);
							}
						
						if(array[0]==1 && array[1]==2 && array[2]==3 && array[3]==4 && array[4]==5 )
							{
								for(int i=0; i<array.length; i++)
									{
								System.out.println(array[i]);
									}
								filled=true;
								System.out.println("It took "+attempts+" attempts!");
							}
						
						
						else 
							{
								attempts++;
							}
						
					}

			}
	}
