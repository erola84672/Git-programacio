/*
    author:	Erola Ferré Baltrons
    date:	30/09/2025
    version:	1.0
*/

/*
Exercici 2: Donat un número enter, escriu si és un dígit o no.
*/

/*Taula de tests
Entrada			| Sortida esperada
-----------------------------------------------------------------------------------------
435			| "No és un dígit"
8			| "És un dígit"
a			| error d'execució: a no és un enter
*/

import java.util.*;

public class Digit{
	public static void main(String[] args){
		Scanner entrada = new Scanner(System.in);
		int num;

		System.out.println("Introdueix un enter: ");
		num = entrada.nextInt();
		if (num >= 0 && num <= 9) {
			System.out.println(num + " és un dígit");
		} else {
			System.out.println(num + " no és un dígit");
		}
	}
}

			
