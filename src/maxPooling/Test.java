package maxPooling;
import java.util.Scanner;
public class Test {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Matriz matrizOrig = new Matriz(6,6);
		 
		for(int i= 0; i<matrizOrig.getFilas(); i++) {
			for(int j=0; j<matrizOrig.getColumnas(); j++) {
				System.out.println("Ingrese valor m[" + (i+1) + "][" + (j+1) + "]");
				char c = scan.next().charAt(0);
				matrizOrig.setValor(i, j, c);
			}
		}
		System.out.println(matrizOrig);
	
		Matriz nueva = matrizOrig.maxPooling(3);
		System.out.println(nueva);
	}

}
