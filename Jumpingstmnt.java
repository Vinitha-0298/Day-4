package jumpingstmnt;

public class Jumpingstmnt {
	

	public static void main(String[] args) {
		int i=21;
		System.out.println("The odd numbers between 21 to 40: ");
	    while (i<=40)
		{
			if(i%2 == 0)
			{	
			    i++;
			    continue;
		}
			
			System.out.println(i);
			i++;

	}

}
}

