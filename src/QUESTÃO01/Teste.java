package QUESTÃO01;

public class Teste {

	public static void main(String[] args) {
		
		Despertador Acordar = new Despertador();
		Horas p1 = new Horas();
		Horas p2 = new Horas();
		
		p1.setHoras(14);
		p1.setMinutos(14);
		p1.setSegundos(35);
		
		p2.setHoras(14);
		p2.setMinutos(14);
		p2.setSegundos(36);
		
		Acordar.setTimeDespertar(p1);
		Acordar.setTimeAtual(p2);
		
		System.out.println(Acordar.notificarAlarme());
		
		System.out.println(p1.toString());
		System.out.println(p2.toString());
	}

}
