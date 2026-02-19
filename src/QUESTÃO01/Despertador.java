package QUESTÃO01;

public class Despertador {

	private Horas timeAtual;
	private Horas timeDespertar;
	
	public Despertador() {
		this.timeAtual = new Horas();
		this.timeDespertar= new Horas();
	}

	public Horas getTimeAtual() {
		return timeAtual;
	}

	public void setTimeAtual(Horas timeAtual) {
		this.timeAtual = timeAtual;
	}

	public Horas getTimeDespertar() {
		return timeDespertar;
	}

	public void setTimeDespertar(Horas timeDespertar) {
		this.timeDespertar = timeDespertar;
	}
	
	
	public String notificarAlarme() {
		
		if (this.timeAtual.getHoras()==this.timeDespertar.getHoras()&&this.timeDespertar.getMinutos()==this.timeAtual.getMinutos()&&this.timeAtual.getSegundos()==this.timeDespertar.getSegundos()) {
		return "Hora de Acordar!";
		}else {
			return "Dormir!";
		}
	}
}
