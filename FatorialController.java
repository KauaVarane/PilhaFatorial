package Controller;

//Importando biblioteca
import Lib.Pilhaint.Pilha;

public class FatorialController {
	public int fatorial (int numero)  {
//		Instancia a pilha 
		Pilha pilhaA = new Pilha();
		Pilha pilhaB = new Pilha();
		int resultado = 1;
		
//		Empilhamento do número
		pilhaA.push(numero);
		for(int i = numero-1; i > 0 ; i-- ) {
			pilhaA.push(i);
		}
		
//		Multiplicando o número 
		while (!pilhaA.isEmpty()) {
		    try {
		        int valor = pilhaA.pop();
		        pilhaB.push(valor);
		        resultado = resultado * valor;
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
		return resultado;
	}
}
