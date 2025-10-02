/*
    author:	Erola Ferré Baltrons
    date:	30/09/2025
    version:	1.0
*/

/*
Exercici 3: Donada l'edat d'una persona el 31 de desembre del 2025, calcula el seu amy
de naixement i en quin any tindrà el doble de l'edat que té el 31 de desembre del 2025.
*/

/*Taula de tests
Entrada			| Sortida esperada
--------------------------------------------------------------------------------------
35			| 1990, 2060
4			| 2021, 2029
a			| error d'execució: a no és un enter
*/

import java.util.*;

public class Edat{
	public static void main(String[] args){
		Scanner entrada = new Scanner(System.in);
		int edat, anyNaix, anyDoble;

		System.out.println("Quina edat tindràs el 31 de desembre del 2025? ");
		edat = entrada.nextInt();
		anyNaix = 2025 - edat;
		anyDoble = 2025 + edat;

		System.out.println("Vas néixer el " + anyNaix + " i l'any " + anyDoble
				   + " tindràs " + 2 * edat + " anys, el doble de la"
				   + " teva edat actual");
	}
}
