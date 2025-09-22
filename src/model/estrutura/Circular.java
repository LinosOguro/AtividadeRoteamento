package model.estrutura;

public class Circular {
	private No<Fifo> inicio = null;
	
	public No<Fifo> getInicio(){
		return inicio;
	}
	
	public void append(String type, String dados) {
		if (this.inicio == null) {
			Fifo fifo = new Fifo(type);
			fifo.add(dados);
			No<Fifo> novoNo = new No<>(fifo);
			novoNo.setProximo(novoNo);
			inicio = novoNo;
			return;
		}
		
		No<Fifo> buffer = inicio;
		do {
			if (buffer.getFifo().getType().equals(type)) {
				buffer.getFifo().add(dados);
				return;
			}
			buffer = buffer.getProximo();
		} while (buffer != inicio);
		
		Fifo fifo = new Fifo(type);
		fifo.add(dados);
		No<Fifo> novoNo = new No<>(fifo);
		
		No<Fifo> ultimo = inicio;
		while(ultimo.getProximo() != inicio)
			ultimo = ultimo.getProximo();
		ultimo.setProximo(novoNo);
		novoNo.setProximo(inicio);
	}
}
