package LoopPrograms;

public class whileLoop {

	public static void main(String[] args) {
		
		int i = 1, sum = 10;
		
		
		while ( i <= 10 ) 
		{
			System.out.println(i);
			sum +=i;
			i++;
		}
    System.out.println("sum = " + sum);
    
	}

}
