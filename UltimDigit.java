/*
    author:	Erola Ferré Baltrons
    date:	30/09/2025
    version: 	1.0
*/

/*
Exercici 1: Feu un programa que donat un nombre enter escrigui la seva última xifra.
*/

/* Taula de tests
Entrada		| Sortida esperada
-----------------------------------------------------------------------------------
436		| 6
8		| 8
3294792347	| error d'execució: enter fora de rang
*/

import java.util.*;

public class UltimDigit{
	public static void main (String [] args){
		Scanner entrada = new Scanner(System.in);
		int numero, ultimDigit;

		System.out.println("Introdueix un enter: ");
		numero = entrada.nextInt();
		ultimDigit = numero % 10;

		System.out.println("L'últim digit de " + numero + " és " + ultimDigit);
	 }
}	
