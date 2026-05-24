package maxPooling;

public class Matriz {
	private char[][] matriz;
	private int filas, columnas;
	
	public Matriz(int m, int n) {
		matriz = new char[m][n];
		this.filas = m;
		this.columnas = n;
	}
	
	public int getFilas() {
		return filas;
	}
	
	public int getColumnas() {
		return columnas;
	}
	
	public void setValor(int x, int y, char valor) {
		if(x >= 0 && x < getFilas() && y >= 0 && y < getColumnas() ) {
			matriz[x][y] = valor;
		}
	}
	
	public char getValor(int x, int y) {
		char valor = ' ';
		if(x >= 0 && x < getFilas() && y >= 0 && y < getColumnas()) {
			valor+= matriz[x][y];
		}
		else {
			System.out.println("Error, fuera de rango");
		}
		
		return valor;
	}
	
	@Override
	public String toString() {
		String resultado = "";
		for(int i=0; i<getFilas(); i++) {
			for(int j=0; j<getColumnas(); j++) {
				resultado+= matriz[i][j] + "\t";
			}
			resultado+= "\n";
		}
		return resultado;
	}
	
	//Metodo maxPooling para mascara de tamaño n x n
	public Matriz maxPooling(int n) {
		if(getFilas() % n != 0 || getColumnas() % n != 0) {
			System.out.println("No se puede aplicar max pooling");
			return null;
		}
		Matriz nueva = new Matriz(getFilas()/n, getColumnas()/n);
		
		int nuevaFila = 0;
		
		for(int i=0; i<getFilas(); i+=n) {
			int nuevaColumna = 0;
			for(int j=0; j<getColumnas(); j+=n){
				char max = matriz[i][j];
				
				for(int k=0; k<n; k++) {
					for(int l=0; l<n; l++) {
						if(matriz[i+k][j+l] > max) {
							max = matriz[i+k][j+l];
						}
					}
				}
				nueva.setValor(nuevaFila,nuevaColumna,max);
				nuevaColumna++;
			}
			nuevaFila++;
		}
		
		return nueva;
		
	}
	
	
}
