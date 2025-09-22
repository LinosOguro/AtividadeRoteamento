package model.estrutura;

public class No<T> {
	private T fifo;
	private No<T> proximo;
	
	public No(T fifo) {
		this.fifo = fifo;
	}
	
	public T getFifo() {
		return fifo;
	}
	
	public No<T> getProximo(){
		return proximo;
	}
	
	public void setProximo(No<T> proximo) {
		this.proximo = proximo;
	}
}
