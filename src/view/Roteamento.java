package view;

import controller.RoteamentoController;

public class Roteamento {
	
	public static void main(String[] args) {
		RoteamentoController controller = new RoteamentoController();
		
		controller.adicionar("http", "req1");
		controller.adicionar("http", "req2");
		controller.adicionar("http", "req3");
		controller.adicionar("pop", "msg1");
		controller.adicionar("smtp", "mail1");
		
		controller.processarSaida();
	}
}
