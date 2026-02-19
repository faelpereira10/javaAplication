package Questão2;

import java.util.ArrayList;

public class Patio {

	private ArrayList<Deposito> deposito;
	
	public Patio () {
		
		this.deposito= new ArrayList<Deposito>();
		
	}
	
	public void adicionarDeposito(Deposito d) {
		
		this.deposito.add(d);
		
	}
	
	public ArrayList<Deposito> getDeposito(){
		
		return deposito;
		
	}
	
	public String totalDeMaterial() {
		
		int somaCimento=0;
		int somaCal=0;
		int somaAreia=0;
		for(Deposito d: deposito ) {

			somaCimento+=d.getSacosDeCimento();
			somaAreia+=d.getCaminhaoDeAreia();
			somaCal+=d.getSacosDeCal();
	
		}
		return "Voce tem o total de: \n"+somaAreia+ " Caminhoes de areia\n"+ somaCimento+" Saco de Cimentos\n" + somaCal +" Sacos de Cal";
	}
	
}
