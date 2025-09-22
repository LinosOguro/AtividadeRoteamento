package model.estrutura;

import java.util.LinkedList;
import java.util.Queue;

public class Fifo {
	private String type;
	private Queue<String> dados;
	
	public Fifo(String type) {
		this.type = type;
		this.dados = new LinkedList<>();
	}
	
	public String getType() {
		return type;
	}
	
	public void add(String dado) {
		dados.offer(dado);
	}
	
	public String remove() {
		return dados.poll();
	}
	
	public boolean isEmpty() {
		return dados.isEmpty();
	}
}
