package c.austris;

import java.util.Scanner;

public class SlotMachine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Kārlis dodas uz kazino un griež spēļu aparātus.
		// Aparātā ir 3 spineri, katrā ir 10% iespēja
		// iegūt laimīgos 7-niekus. 
		// Lai iegūtu laimestu, Kārlim ir jāiegūst 3 7nieki
		// vienā griezienā. Cik daudz laimestu Kārlis iegūs 
		// pēc n griezieniem?
		Scanner data = new Scanner(System.in);
		int w = 0;
		System.out.println("Enter a number of Slot Machine attempts.");
		int n = data.nextInt();
		int i;
		data.close();
		if (n<=0) {
			System.out.println("You decide to leave the casino instead.");
			
		} else {
			for (i=n; i>=0; i--) {
				int x =(int)(Math.random()*10);
				int y =(int)(Math.random()*10);
				int z =(int)(Math.random()*10);
				if (x==7) {
					if (y==7) {
						if (z==7) {
							w=w+1;
						}
					} 
					
			}
			System.out.println(x+"|"+y+"|"+z);
		}
	}
		
		System.out.println("Out of "+n+" attempts you won "+w+" Jackpots.");
	}	
}
