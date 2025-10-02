/*
    author:	Erola Ferré Baltrons
    date:	30/9/2025
    version:	1.0
*/

/*
Exercici 8: Feu un programa que donats dos rectangles (amb costats paral·lels als
eixos) definits com al problema anterior, calcula el rectangle mínim que els conté.
Si els rectangles no intersecten, s'hauria de mostrar un missatge "No intersecten,
no hi ha rectangle mínim".
*/

/* Taula de tests
Entrada				| Sotrida esperada
----------------------------------------------------------------
2244 3366			| 3344
1122 4477			| "No hi ha interesecció"
*/


import java.util.*;

public class InterseccioRectangles{
	public static void main( String [] args){
		int coord1, coord2, coord3, coord4;
		int coorda, coordb, coordc, coordd;
		Scanner entrada = new Scanner(System.in);

		System.out.println("Escriu el primer punt del primer rectangle: ");
		coord1 = entrada.nextInt();
		System.out.println("Escriu el segon punt del segon rectangle: ");
		coord2 = entrada.nextInt();
		System.out.println("Escriu el tercer punt del primer rectangle: ");
		coord3 = entrada.nextInt();
		System.out.println("Escriu el quart punt del primer rectangle: ");
		coord4 = entrada.nextInt();
		
		System.out.println("Escriu el primer punt del primer rectangle: ");
		coorda	= entrada.nextInt();
		System.out.println("Escriu el segon punt del primer rectangle: ");
		coordb	= entrada.nextInt();
		System.out.println("Escriu el tercerr punt del primer rectangle: ");
		coordc	= entrada.nextInt();
		System.out.println("Escriu el quart  punt del primer rectangle: ");
		coordd	= entrada.nextInt();

		System.out.println(coord1, coorda);	
	
	}
}
