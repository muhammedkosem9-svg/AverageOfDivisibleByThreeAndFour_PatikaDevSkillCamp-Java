package program;

import java.util.Scanner;

public class Main {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int number = in.nextInt();
		
		in.close();
		
		System.out.println(calculator(number));
			
		}
	
	
	public static double calculator(int number) {
		
		double total = 0;
		double average = 0;
		int counter = 0;
		
    for(int i = 1 ; i <= number ; i++){
			
			if(i % 3 == 0 && i % 4 == 0) {
				
				total += i;
				counter += 1;
				}
			}
    average = total / counter;
    
    if (counter <= 0 ) return 0;
	
	return average;
}		

}
