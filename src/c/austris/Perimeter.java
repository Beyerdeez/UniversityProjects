package c.austris;

import java.util.Scanner;

public class Perimeter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Dārznieks ir izdomājis apžogot savu mazdārziņu,
		//viena dārziņa mala ir..teiksim 8 metri metri un
		//otra ir 6. Cik daudz 10-metrīgu stiepļa žogu ruļļu dārzniekam jāperk,
		//lai nožogotu savu mazdārziņu?
		Scanner data = new Scanner(System.in);
		System.out.print("Enter lateral length for the garden: ");
		int a = data.nextInt();
		System.out.print("Enter longtitudal length for the garden: ");
		int b = data.nextInt();
		if (a<=0 || b<=0) {
			System.out.println("There's no garden to fence!");
		} else {
			int p = 2 * ( a + b );
			double r = (1.0 * p) / 10;
			double r2 = Math.ceil(r);
			System.out.println("You'll need to buy "+r2+" rolls of fence to cover your garden's "+p+" perimeter.");
			}
		data.close();
		}

}
