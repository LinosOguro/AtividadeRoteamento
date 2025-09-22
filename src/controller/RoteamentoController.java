package controller;

import model.estrutura.Circular;
import model.estrutura.Fifo;
import model.estrutura.No;

public class RoteamentoController {
	private Circular lista;
	
	public RoteamentoController() {
		this.lista = new Circular();
	}
	
	public void adicionar(String type, String dado) {
		lista.append(type, dado);
	}
	
	public void processarSaida() {
		if (lista.getInicio() == null) {
			System.out.println("Lista vazia, nada a processar.");
			return;
		}
		
		No<Fifo> atual = lista.getInicio();
		boolean haDados;
		
		do {
			haDados = false;
			No<Fifo> buffer = atual;
			
			do {
				Fifo fila = buffer.getFifo();
				if (!fila.isEmpty()) {
					String dado = fila.remove();
					System.out.println("Saída (" + fila.getType() + "): " + dado);
					haDados = true;
				}
				buffer = buffer.getProximo();
			} while (buffer != atual);
		} while (haDados);
	}
}
