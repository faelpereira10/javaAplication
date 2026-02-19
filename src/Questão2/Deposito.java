package Questão2;

public class Deposito {
	
	private int sacosDeCimento;
	private int sacosDeCal;
	private int caminhaoDeAreia;
	
	public Deposito () {
		this.sacosDeCimento = 0;
		this.sacosDeCal = 0;
		this.caminhaoDeAreia = 0;
	}
	
	public Deposito(int cimento,int cal, int areia) {
		this.caminhaoDeAreia = areia;
		this.sacosDeCal =  cal;
		this.sacosDeCimento = cimento;
	}

	public int getSacosDeCimento() {
		return sacosDeCimento;
	}

	public void setSacosDeCimento(int sacosDeCimento) {
		this.sacosDeCimento = sacosDeCimento;
	}

	public int getSacosDeCal() {
		return sacosDeCal;
	}

	public void setSacosDeCal(int sacosDeCal) {
		this.sacosDeCal = sacosDeCal;
	}

	public int getCaminhaoDeAreia() {
		return caminhaoDeAreia;
	}

	public void setCaminhaoDeAreia(int caminhaoDeAreia) {
		this.caminhaoDeAreia = caminhaoDeAreia;
	}
	
}
