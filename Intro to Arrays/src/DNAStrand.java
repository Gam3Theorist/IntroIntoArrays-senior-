import java.util.Scanner;
public class DNAStrand
	{

		public static void main(String[] args)
			{
				Scanner userInput = new Scanner(System.in);
				System.out.println("Insert a dna strand of A, T, C, and G!");
				
				String dna = userInput.nextLine().toUpperCase();
				boolean mutation=false;
				
				String[] dnaArray = dna.split("");
				
				
				
				for(int i=0; i<dnaArray.length; i++)
					{
						if(dnaArray[i].equals("A") )
							{
								dnaArray[i]= "T";
							}
					else if(dnaArray[i].equals("T"))
							{
								dnaArray[i]= "A";
							}
					else if(dnaArray[i].equals("G") )
						{
							dnaArray[i]= "C";
						}
						
					else if(dnaArray[i].equals("C") )
						{
							dnaArray[i]= "G";
						}
					else 
						{
							mutation=true;
						}
						
						
						if (mutation==true)
							{
								System.out.println("  You have a mutation!  ");
							}
						else 
							{
								System.out.print((dnaArray[i]));
							}
						mutation=false;
						
					}
				
				
			}
	}
