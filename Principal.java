package View;

import javax.swing.JOptionPane;

import Controller.FatorialController;

public class Principal {
	public static void main (String[] args){
		FatorialController f = new FatorialController();
		
		int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número de 0 a 10: "));
		
//		Verificando se o número esta correto 
		while( numero < 0 || numero > 10) {
			numero = Integer.parseInt(JOptionPane.showInputDialog("Número fora do limite digite novamente ( 0 a 10 ): "));
		}
		
//		Exibindo o resultado 
		try {
			int resultado = f.fatorial(numero);
			JOptionPane.showMessageDialog(null, "Fatorial de "+numero+" é igual a : "+resultado);
		}
		catch(Exception e ) {
			e.printStackTrace();
		}
	}
}
