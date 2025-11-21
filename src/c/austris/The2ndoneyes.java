package c.austris;

import java.util.Scanner;

public class The2ndoneyes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 3 rallija braucēji sacentās pa 
		//vienu un to pašu trasi,
		//pirmais finišēja 4 minūtēs, otrs 3:30, 
		//un trešais 3:45. 
		//Kurš no rallija braucējiem uzvarēja?
		Scanner data = new Scanner(System.in);
		System.out.print("Enter 1st Racer's lap time in seconds:");
		double t1 = data.nextDouble();
		System.out.print("Enter 2nd Racer's lap time in seconds:");
		double t2 = data.nextDouble();
		System.out.print("Enter 3rd Racer's lap time in seconds:");
		double t3 = data.nextDouble();
		if (t1<t2 && t1<t3) {
			System.out.println("1st Racer had won at "+t1+" seconds!");
		} else {
			if (t2<t3) {
			System.out.println("2nd Racer had won at "+t2+" seconds!");
			}
			else {
				System.out.println("3rd Racer had won at "+t3+" seconds!");
			}
			
		}
		data.close();
	}

}
