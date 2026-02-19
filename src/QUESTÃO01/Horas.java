package QUESTÃO01;

public class Horas {

	private int horas;
	private int minutos;
	private int segundos;
	
	public Horas() {
		
		this.horas    = 0;
		this.minutos  = 0;
		this.segundos = 0;
	}

	public int getHoras() {
		return horas;
	}

	public void setHoras(int horas) {
		this.horas = horas;
	}

	public int getMinutos() {
		return minutos;
	}

	public void setMinutos(int minutos) {
		this.minutos = minutos;
	}

	public int getSegundos() {
		return segundos;
	}

	public void setSegundos(int segundos) {
		this.segundos = segundos;
	}
	
	@Override
	public String toString() {
		
		return horas+":"+minutos+":"+segundos;
	
	}
	
}
